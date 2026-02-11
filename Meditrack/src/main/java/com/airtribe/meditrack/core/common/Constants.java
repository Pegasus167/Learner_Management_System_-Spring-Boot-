package com.airtribe.meditrack.core.common;

/**
 * Constants for the MediTrack system.
 */
public final class Constants {
    private Constants() {
        throw new AssertionError("Constants class should not be instantiated");
    }

    // Default file paths
    public static final String DEFAULT_CSV_DIR = "data";
    public static final String PATIENTS_FILE = "patients.csv";
    public static final String DOCTORS_FILE = "doctors.csv";
    public static final String APPOINTMENTS_FILE = "appointments.csv";
    public static final String BILLS_FILE = "bills.csv";

    // Default values
    public static final double DEFAULT_CONSULTATION_FEE = 500.0;
    public static final int DEFAULT_PATIENT_AGE = 18;
    public static final String DEFAULT_SPECIALIZATION = "General Physician";

    // Date formats
    public static final String DATE_FORMAT = "yyyy-MM-dd HH:mm";

    // Validations
    public static final int MIN_NAME_LENGTH = 2;
    public static final int MAX_NAME_LENGTH = 50;
    public static final int MIN_PHONE_LENGTH = 10;
    public static final int MAX_PHONE_LENGTH = 15;
    public static final int MIN_AGE = 0;
    public static final int MAX_AGE = 120;
    public static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    public static final String PHONE_REGEX = "^[0-9\\-\\+\\(\\)]+$";
}
