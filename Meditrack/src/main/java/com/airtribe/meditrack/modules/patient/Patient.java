package com.airtribe.meditrack.modules.patient;

import com.airtribe.meditrack.core.common.Person;

/**
 * Patient entity extending Person.
 */
public class Patient extends Person {
    private int age;

    public Patient(int id, String name, String email, String phone, int age) {
        super(id, name, email, phone);
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        return new Patient(this.id, this.name, this.email, this.phone, this.age);
    }

    @Override
    public String toString() {
        return String.format("Patient: %s, Age: %d", super.toString(), age);
    }
}
