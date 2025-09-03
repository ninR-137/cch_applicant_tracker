package com.example.demo.models;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "schedules")
public class Schedule {
    
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String date;
    private String time;
    private String status;
    private String link;

    @ManyToOne
    @JoinColumn(name = "applicant_id", nullable = false)
    private Applicant applicant;

    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @ManyToOne
    @JoinColumn(name = "facility_id", nullable = false)
    private Facility facility;

    public Schedule(Applicant applicant, Job job, Facility facility){
        this.applicant = applicant;
        this.job = job;
        this.facility = facility;
    }
    
    public static String getDateFromScheduleString(String scheduleString) {
        String[] parts = scheduleString.split(",");
        if (parts.length < 2) {
            throw new IllegalArgumentException("Invalid schedule string format: " + scheduleString);
        }
        String draftDate = parts[0].trim();
        // We want to turn invalid dates to valid ones, so we can use a simple regex to check the format
        // Sample format : MM/dd/yy
        //Split by "/"
        String[] dateParts = draftDate.split("/");
        if (dateParts.length != 3) {
            throw new IllegalArgumentException("Invalid date format in schedule string: " + draftDate + " parts : " + dateParts.length + ", expected 3 parts (MM/dd/yy)");
        }
        String month = dateParts[0];
        String day = dateParts[1];
        String year = dateParts[2];

        //if month is 1 digit make it 2
        if(month.length() == 1) {
            month = "0" + month;
        }
        //if day is 1 digit make it 2
        if(day.length() == 1) {
            day = "0" + day;
        }

        draftDate = month + "/" + day + "/" + year;

        if (!draftDate.matches("^(0[1-9]|1[0-2])/(0[1-9]|[12][0-9]|3[01])/(\\d{2})$")) {
            throw new IllegalArgumentException("Invalid date format in schedule string: " + draftDate + "expected : MM/dd/yy");
        }
        return draftDate;
    }

    public static String getTimeFromScheduleString(String scheduleString) {
        String[] parts = scheduleString.split(",");
        if (parts.length < 2) {
            throw new IllegalArgumentException("Invalid schedule string format: " + scheduleString);
        }
        String time = parts[1].trim();
        
        // Check if time contains a colon (required for valid time format)
        if (!time.contains(":")) {
            throw new IllegalArgumentException("Invalid time format: " + time + " (missing colon)");
        }
        
        //use regex to get the hours, time and AM/PM or am/pm
        String[] timeParts = time.split(":");
        if (timeParts.length < 2) {
            throw new IllegalArgumentException("Invalid time format: " + time + " (missing hour or minute)");
        }
        
        String hour = timeParts[0].trim();
        String minutePart = timeParts[1].trim();
        
        // Validate hour is numeric
        try {
            int hourNum = Integer.parseInt(hour);
            if (hourNum < 1 || hourNum > 12) {
                throw new IllegalArgumentException("Invalid hour: " + hour + " (must be 1-12)");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid hour format: " + hour);
        }

        // Extract minute and AM/PM from the minute part
        String minute = "";
        String amPm = "";
        
        // Split minute part by space to separate minute from AM/PM
        String[] minuteComponents = minutePart.split("\\s+");
        minute = minuteComponents[0].replaceAll("[^0-9]", "");
        
        // Find AM/PM using regex
        Pattern pattern = Pattern.compile("(AM|PM|am|pm)");
        Matcher matcher = pattern.matcher(minutePart);

        if (matcher.find()) {
            amPm = matcher.group(0).toUpperCase();
        } else {
            // Append "AM" or "PM" depending on time
            if (Integer.parseInt(hour) < 12) {
                amPm = "AM";
            } else {
                amPm = "PM";
            }
        }
        
        // Validate minute
        if (minute.isEmpty()) {
            throw new IllegalArgumentException("Invalid minute format in: " + time);
        }
        
        try {
            int minuteNum = Integer.parseInt(minute);
            if (minuteNum < 0 || minuteNum > 59) {
                throw new IllegalArgumentException("Invalid minute: " + minute + " (must be 0-59)");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid minute format: " + minute);
        }

        // Make sure hour is 2 digits
        if (hour.length() == 1) {
            hour = "0" + hour;
        }

        // Make sure minute is 2 digits
        if (minute.length() == 1) {
            minute = "0" + minute;
        }
        
        String formattedTime = hour + ":" + minute + " " + amPm;
        return formattedTime;
    }
}
