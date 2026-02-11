package com.airtribe.meditrack.modules.scheduling;

import java.time.LocalDateTime;

/**
 * Immutable bill summary.
 */
public final class BillSummary {
    private final int billId;
    private final int appointmentId;
    private final int patientId;
    private final int doctorId;
    private final double consultationFee;
    private final double finalAmount;
    private final String billingStrategy;
    private final LocalDateTime billDate;

    public BillSummary(int billId, int appointmentId, int patientId, int doctorId,
                       double consultationFee, double finalAmount, String billingStrategy,
                       LocalDateTime billDate) {
        this.billId = billId;
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.consultationFee = consultationFee;
        this.finalAmount = finalAmount;
        this.billingStrategy = billingStrategy;
        this.billDate = billDate;
    }

    public int getBillId() {
        return billId;
    }

    public int getAppointmentId() {
        return appointmentId;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public double getFinalAmount() {
        return finalAmount;
    }

    public String getBillingStrategy() {
        return billingStrategy;
    }

    public LocalDateTime getBillDate() {
        return billDate;
    }

    @Override
    public String toString() {
        return String.format("Bill ID: %d, Appointment ID: %d, Patient ID: %d, Doctor ID: %d, " +
                "Consultation Fee: %.2f, Final Amount: %.2f, Strategy: %s, Date: %s",
                billId, appointmentId, patientId, doctorId, consultationFee, finalAmount,
                billingStrategy, billDate);
    }
}
