package com.airtribe.meditrack.modules.doctor;

import com.airtribe.meditrack.core.common.Person;

/**
 * Doctor entity extending Person.
 */
public class Doctor extends Person {
    private String specialty;
    private double consultationFee;

    public Doctor(int id, String name, String email, String phone, String specialty, double consultationFee) {
        super(id, name, email, phone);
        this.specialty = specialty;
        this.consultationFee = consultationFee;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        this.consultationFee = consultationFee;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return new Doctor(this.id, this.name, this.email, this.phone, this.specialty, this.consultationFee);
    }

    @Override
    public String toString() {
        return String.format("Doctor: %s, Specialty: %s, Fee: %.2f", super.toString(), specialty, consultationFee);
    }
}
