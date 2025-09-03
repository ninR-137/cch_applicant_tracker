package com.example.demo.utils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.repository.FacilityRepository;

public class ExtractionMethods {

    @Autowired
    private static FacilityRepository facilityRepository;

    public static String setDate(String input) {
	    String pattern = "\\b\\w+ \\d{1,2}, \\d{4} \\d{1,2}:\\d{2} [APM]{2}\\b";
        Pattern p = Pattern.compile(pattern);
        Matcher m = p.matcher(input);
        if (m.find()) {
            return m.group();
        }
        return "Not found";
    }

    public static String extractNumber(String text){
		Pattern pattern = Pattern.compile("\\+1(\\d{10})");
        Matcher matcher = pattern.matcher(text);

        while (matcher.find()) {
            return matcher.group(1); // Extract the number without +1;
            
        }
        return "Not Found";
	}

    public static String extractFacility(String text) {
		// Create a regex pattern that matches any of the strings
        StringBuilder patternBuilder = new StringBuilder();

        //Get list of facility display names from database
        List<String> facilityDisplayNames = facilityRepository.findAllDisplayNames();

        for (String facilityName : facilityDisplayNames) {
            patternBuilder.append(Pattern.quote(facilityName));
            patternBuilder.append("|");
        }

        Pattern pattern = Pattern.compile(patternBuilder.toString());

        // Check if the input contains any of the specified strings
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            String facility = matcher.group();
            return facility;
        }

        return "Not Found";
	}

    
    public static String extractName(String text) {
        String datePattern = "\\b\\w{3} \\d{1,2}, \\d{4} \\d{1,2}:\\d{2} [AP]M\\b";
        Pattern pattern = Pattern.compile(datePattern);
        String date = "";
        String candidateName = "";

        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            date = matcher.group();
            int dateEndIndex = matcher.end();
            int fullResumeIndex = text.indexOf(" Full Resume");
            if (fullResumeIndex != -1) {
                // Extract the substring between the date and "Full Resume"
                String nameSection = text.substring(dateEndIndex, fullResumeIndex).trim();
                // Remove any trailing numbers
                candidateName = nameSection.replaceAll("\\d+$", "").trim();
            } else {
                // If "Full Resume" is not found, extract the first two words after the date
                String[] words = text.substring(dateEndIndex).trim().split("\\s+");
                if (words.length >= 2) {
                    candidateName = words[0] + " " + words[1];
                } else if (words.length == 1) {
                    candidateName = words[0];
                }
            }

        }

        return candidateName;
    }

    public static String extractJobTitle(String text) {
        // Regex: Find the line after the name and before the line ending with "Applicants"
        Pattern pattern = Pattern.compile("(?m)^([^\r\n]+)\\r?\\n([^\r\n]+)\\r?\\n\\d+ Applicants");
        Matcher matcher = pattern.matcher(text);
        if (matcher.find()) {
            // matcher.group(2) is the line between name and Applicants
            return matcher.group(2).trim();
        }
        // Fallback: Try to find any line ending with "Applicants" and get the previous line
        String[] lines = text.split("\\r?\\n");
        for (int i = 1; i < lines.length; i++) {
            if (lines[i].trim().matches("\\d+ Applicants")) {
                return lines[i - 1].trim();
            }
        }
        return "Not Found";
    }

    
    public static String extractStatus(String text) {
        for(Status status : Status.values()) {
            if (text.contains(status.toString())) {
                return Status.convertedStatus(status.toString());
            }
        }
        return "Not Found";
    }

    public static String extractSchedule(String buffer) {
	    
        // Define the regex pattern to match the interview schedule details
        String regex = "(\\w+ \\d+, \\d{4} \\d{2}:\\d{2} [AP]M) Eastern Time";

        // Compile the pattern
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(buffer);

        // Find and print the interview schedule details
        if (matcher.find()) {
            String dateTimeStr = matcher.group(1);
            try {
                // Parse the date and time string
                SimpleDateFormat inputFormat = new SimpleDateFormat("MMMM dd, yyyy hh:mm a");
                Date date = inputFormat.parse(dateTimeStr);

                // Format the date and time to the desired format
                SimpleDateFormat outputFormat = new SimpleDateFormat("MM/dd/yy, hh:mm a");
                String formattedDateTime = outputFormat.format(date);

                return formattedDateTime;
            } catch (Exception e) {
                return "Not Found";
            }
        } else {
            return "Not Found";
        }
    }
}
