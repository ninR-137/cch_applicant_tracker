package com.example.demo.utils;


public enum Status {
    SCHEDULED("Interview Scheduled"),
    VOICEMAIL("Voicemail"),
    NOT_QUALIFIED("Not Qualified"),
    ON_TERMLIST("Previously Employed at CCH"),
    RESCHEDULED("Rescheduled"),
    NOT_ELIGIBLE("Not Eligible for Rehire");

    private final String status;

    Status(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return status;
    }

    public static boolean isValidStatus(String status) {
        for (Status s : Status.values()) {
            if (s.status.equalsIgnoreCase(status)) {
                return true;
            }
        }
        return false;
    }

    public static String convertedStatus(String status) {
        switch (status) {
            case "Interview Scheduled":
                return "Scheduled";
            case "Voicemail":
                return "Voicemail";
            case "Not Qualified":
                return "NotQualified";
            case "Previously Employed at CCH":
                return "PreviouslyEmployedatCCH";
            case "Not Eligible for Rehire":
                return "NotEligibleforRehire";
            case "Rescheduled":
                return "Rescheduled";
            default:
                return ""; // Return empty string for invalid status
        }
    }
}
