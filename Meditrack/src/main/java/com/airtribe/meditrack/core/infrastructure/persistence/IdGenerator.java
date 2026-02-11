package com.airtribe.meditrack.core.infrastructure.persistence;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Thread-safe ID generator using AtomicInteger to simulate a distributed ID system.
 */
public class IdGenerator {
    private static final AtomicInteger PATIENT_ID = new AtomicInteger(0);
    private static final AtomicInteger DOCTOR_ID = new AtomicInteger(0);
    private static final AtomicInteger APPOINTMENT_ID = new AtomicInteger(0);
    private static final AtomicInteger BILL_ID = new AtomicInteger(0);

    private IdGenerator() {
        throw new AssertionError("IdGenerator should not be instantiated");
    }

    /**
     * Generates a unique patient ID.
     *
     * @return new patient ID
     */
    public static int generatePatientId() {
        return PATIENT_ID.incrementAndGet();
    }

    /**
     * Generates a unique doctor ID.
     *
     * @return new doctor ID
     */
    public static int generateDoctorId() {
        return DOCTOR_ID.incrementAndGet();
    }

    /**
     * Generates a unique appointment ID.
     *
     * @return new appointment ID
     */
    public static int generateAppointmentId() {
        return APPOINTMENT_ID.incrementAndGet();
    }

    /**
     * Generates a unique bill ID.
     *
     * @return new bill ID
     */
    public static int generateBillId() {
        return BILL_ID.incrementAndGet();
    }
}
