package com.example.demo.models;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.example.demo.repository.ApplicantRepository;
import com.example.demo.repository.FacilityRepository;
import com.example.demo.repository.JobRepository;
import com.example.demo.repository.NotesRepository;
import com.example.demo.repository.ScheduleRepository;

@DataJpaTest
public class ApplicantIntegrationTest {

    @Autowired
    private ApplicantRepository applicantRepository;
    
    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private NotesRepository notesRepository;

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private FacilityRepository facilityRepository;

    @Test
    void testApplicantJobsAndNotesPersistence() {
        Applicant applicant = new Applicant();
        applicant.setName("John Doe");

        Facility facility = new Facility();
        facility.setName("Meadowbrook");
        facility.setLocation("123 Main St");
        facility.setRecipients("HR");
        facility.setHrContact("Jane Smith");

        Job job = new Job();
        job.setTitle("Poop Cleaner");
        job.setFacility(facility);
        applicant.applyToJob(job);

        ApplicantNotes note = new ApplicantNotes(applicant, "This applicant is very interested in poop.");
        applicant.addNotes(note);

        Schedule schedule = new Schedule(applicant, job, facility);
        schedule.setDate("09/05/25");
        schedule.setTime("12:00 PM");
        schedule.setStatus("Pending");
        schedule.setLink("http://zoom.us/j/123456789");
        applicant.addSchedule(schedule);
        
        facilityRepository.save(facility);
        applicantRepository.save(applicant);
        jobRepository.save(job);
        notesRepository.save(note);
        scheduleRepository.save(schedule);

        Applicant foundApplicant = applicantRepository.findById(applicant.getId()).orElse(null);
        assertNotNull(foundApplicant);
        assertEquals(applicant.getName(), foundApplicant.getName());
        assertEquals(applicant.getAppliedJobs(), foundApplicant.getAppliedJobs());
        assertEquals(applicant.getNotes(), foundApplicant.getNotes());

        Job foundJob = jobRepository.findById(job.getId()).orElse(null);
        assertNotNull(foundJob);
        assertEquals(job.getTitle(), foundJob.getTitle());
        assertEquals(job.getApplicants(), foundJob.getApplicants());

        ApplicantNotes foundNote = notesRepository.findById(note.getId()).orElse(null);
        assertNotNull(foundNote);
        assertEquals(note.getNote(), foundNote.getNote());
        assertEquals(note.getCreatedAt(), foundNote.getCreatedAt());

        Schedule foundSchedule = scheduleRepository.findById(schedule.getId()).orElse(null);
        assertNotNull(foundSchedule);
        assertEquals(schedule.getDate(), foundSchedule.getDate());
        assertEquals(schedule.getTime(), foundSchedule.getTime());
        assertEquals(schedule.getFacility(), foundSchedule.getFacility());
        assertEquals(schedule.getStatus(), foundSchedule.getStatus());
        assertEquals(schedule.getLink(), foundSchedule.getLink());
    }
}
