package com.airtribe.meditrack.modules.scheduling;

import com.airtribe.meditrack.core.common.AppointmentStatus;
import com.airtribe.meditrack.core.common.Person;
import com.airtribe.meditrack.modules.doctor.Doctor;
import com.airtribe.meditrack.modules.patient.Patient;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Appointment entity.
 */
public class Appointment implements Cloneable {
    private final int id;
    private final int patientId;
    private final int doctorId;
    private LocalDateTime appointmentDate;
    private AppointmentStatus status;
    private BillSummary bill;
    private BillingStrategy billingStrategy;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Appointment(int id, int patientId, int doctorId, LocalDateTime appointmentDate) {
        this.id = id;
        this.patientId = patientId;
        this.doctorId = doctorId;
        this.appointmentDate = appointmentDate;
        this.status = AppointmentStatus.SCHEDULED;
    }

    public int getId() {
        return id;
    }

    public int getPatientId() {
        return patientId;
    }

    public int getDoctorId() {
        return doctorId;
    }

    public LocalDateTime getAppointmentDate() {
        return appointmentDate;
    }

    public void setAppointmentDate(LocalDateTime appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public BillSummary getBill() {
        return bill;
    }

    public void setBill(BillSummary bill) {
        this.bill = bill;
    }

    public BillingStrategy getBillingStrategy() {
        return billingStrategy;
    }

    public void setBillingStrategy(BillingStrategy billingStrategy) {
        this.billingStrategy = billingStrategy;
    }

    public String getFormattedDate() {
        return appointmentDate.format(formatter);
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        Appointment cloned = (Appointment) super.clone();
        return cloned;
    }

    @Override
    public String toString() {
        return String.format("Appointment ID: %d, Patient ID: %d, Doctor ID: %d, Date: %s, Status: %s",
                id, patientId, doctorId, getFormattedDate(), status);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Appointment that = (Appointment) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}
