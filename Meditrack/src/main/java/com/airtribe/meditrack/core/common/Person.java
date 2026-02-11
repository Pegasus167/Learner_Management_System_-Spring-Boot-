package com.airtribe.meditrack.core.common;

import java.io.Serializable;

/**
 * Base class for all person entities.
 */
public abstract class Person implements Serializable, Cloneable {
    protected final int id;
    protected String name;
    protected String email;
    protected String phone;

    protected Person(int id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public abstract Object clone() throws CloneNotSupportedException;

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Email: %s, Phone: %s", id, name, email, phone);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id == person.id;
    }

    @Override
    public int hashCode() {
        return id;
    }
}
