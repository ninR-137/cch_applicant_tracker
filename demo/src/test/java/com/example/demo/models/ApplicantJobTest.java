package com.example.demo.models;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class ApplicantJobTest {
    

    @Test
    void testApplyToJob() {
        Applicant applicant = new Applicant();
        applicant.setName("John Doe");
        applicant.setEmailAddress("john.doe@example.com");

        Job job = new Job();
        job.setTitle("Software Engineer");

        applicant.applyToJob(job);

        assertTrue(applicant.getAppliedJobs().contains(job));
    }

    @Test
    void testWithdrawFromJob() {
        Applicant applicant = new Applicant();
        applicant.setName("Jane Smith");

        Job job = new Job();
        job.setTitle("Data Scientist");

        applicant.applyToJob(job);
        applicant.withdrawFromJob(job);

        assertTrue(!applicant.getAppliedJobs().contains(job));
    }


    @Test
    void testAddApplicantToJob() {
        Applicant applicant = new Applicant();
        applicant.setName("Alice Johnson");

        Job job = new Job();
        job.setTitle("Product Manager");

        job.addApplicant(applicant);

        assertTrue(applicant.getAppliedJobs().contains(job));
    }

    @Test
    void testRemoveApplicantFromJob() {
        Applicant applicant = new Applicant();
        applicant.setName("Alice Johnson");

        Job job = new Job();
        job.setTitle("Product Manager");

        job.addApplicant(applicant);
        job.removeApplicant(applicant);

        assertTrue(!applicant.getAppliedJobs().contains(job));
    }

    @Test
    void testAddNoteToApplicant() {
        Applicant applicant = new Applicant();
        applicant.setName("Alice Johnson");

        ApplicantNotes note = new ApplicantNotes(applicant, "This applicant is very interested in poop.");
        applicant.addNotes(note);
        assertTrue(applicant.getNotes().contains(note));
    }
}
