package com.example.demo.utils;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;


public class ExtractionMethodsTest {

    @Test
    void testSetDate() {
        String actualDate = ExtractionMethods.setDate(testBuffer);
        assertEquals(expectedDate, actualDate);
    }

    @Test
    void testExactNumber() {
        String actualNumber = ExtractionMethods.extractNumber(testBuffer);
        assertEquals(expectedNumber, actualNumber);
    }

    @Test
    void testExtractJobTitle() {
        String actualJobTitle = ExtractionMethods.extractJobTitle(testBuffer);
        assertEquals(expectedJobTitle, actualJobTitle);
    }

    @Test
    void testExtractStatus() {
        String actualStatus = ExtractionMethods.extractStatus(testBuffer);
        assertEquals(expectedStatus, actualStatus);
    }

    @Test
    void testExtractSchedule() {
        String actualSchedule = ExtractionMethods.extractSchedule(testBuffer);
        assertEquals(expectedSchedule, actualSchedule);
    }

    @Test
    void testExtractName() {
        String actualName = ExtractionMethods.extractName(testBuffer);
        assertEquals(name, actualName);
    }

    private String expectedDate = "Sep 2, 2025 12:43 PM";
    private String expectedNumber = "5135460446";
    private String expectedJobTitle = "Nightshift (STNAs) CNA (Certified Nursing Assistant)";
    private String expectedStatus = "Scheduled";
    private String expectedSchedule = "09/05/25, 12:30 PM";
    private String name = "Dymond Davis";

    private String testBuffer = """
    apploi_white
    Northcrest Rehab and Nursing Center

    Russel Deoneo

    Nightshift (STNAs) CNA (Certified Nursing Assistant)
    0 Applicants

    Sep 2, 2025 12:43 PM
    Dymond Davis
    18
    Full Resume
    Interview Scheduled
    Actions


    NEW
    Transition to Employee
    1 / 0
    Basic Information
    831 Kirbert Ave, Cincinnati, OH, 45205
    dymondjayla514@gmail.com
    +15135460446
    Source: 
    Work Experience

    Three Rivers Nursing Home, STNA (State Tested Nursing Assistant)
    Dec 2023 - Nov 2024
    No details provided

    Carecore at meadows, STNA (State Tested Nursing Assistant)
    Apr 2023 - Jun 2024
    No details provided
    More Work Experience...

    Education

    High
    High school diploma
    High school diploma

    Interview(s)
    Close
    There are no scheduled interviews with this applicant yet


    Connect Calendly 


    Interview Schedule
    Close
    Job	Date, Time & Duration	Location	Interviewer	Status	
    Nightshift (ST…	September 05, 2025 12:30 PM Eastern Time | 30 Min	7025 Clovernoo…		Scheduled	

    Professional Credential Details

    Close
    Invalid CNA Credentials:  602682721123
    CNA Status:  No name provided
    Last Checked:  9/02/2025 at 12:50 PM
    Re-Check
    Name:  Dymond Davis
    Jurisdiction:  Ohio
    Issue Date:  12/31/1969
    Expiry Date:  N/A
    Credentials Details
    View
    Download
    Upload a New Document

    Document Signing
    Open



    Quick Apply Questions & Answers
    Close
    Submitted Sep 2, 2025 12:43 PM
    Is the phone number you provided a number that can receive text messages?
    Yes
    No
    Do you have a STNA License?
    Yes
    No

    Interview Guide
    Close
    This job doesn’t have an interview guide template. If you’d like to use the interview guide for this job, please click below and then select the template on the job edit page.

    Select Interview Guide
    Home
    Jobs
    Candidates
    Employees
    Reports

    """;
}
