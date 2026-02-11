package com.airtribe.meditrack.core.infrastructure.persistence;

import com.airtribe.meditrack.core.common.Constants;
import com.airtribe.meditrack.core.common.InvalidDataException;

/**
 * Validator class for validating all inputs.
 */
public class Validator {

    private Validator() {
        throw new AssertionError("Validator should not be instantiated");
    }

    /**
     * Validates name.
     *
     * @param name name to validate
     * @return true if valid
     */
    public static boolean isValidName(String name) {
        if (name == null) {
            return false;
        }
        String trimmed = name.trim();
        return trimmed.length() >= Constants.MIN_NAME_LENGTH && trimmed.length() <= Constants.MAX_NAME_LENGTH;
    }

    /**
     * Validates email.
     *
     * @param email email to validate
     * @return true if valid
     */
    public static boolean isValidEmail(String email) {
        if (email == null) {
            return false;
        }
        return email.matches(Constants.EMAIL_REGEX);
    }

    /**
     * Validates phone number.
     *
     * @param phone phone number to validate
     * @return true if valid
     */
    public static boolean isValidPhone(String phone) {
        if (phone == null) {
            return false;
        }
        String trimmed = phone.trim();
        return trimmed.length() >= Constants.MIN_PHONE_LENGTH &&
               trimmed.length() <= Constants.MAX_PHONE_LENGTH &&
               trimmed.matches(Constants.PHONE_REGEX);
    }

    /**
     * Validates age.
     *
     * @param age age to validate
     * @return true if valid
     */
    public static boolean isValidAge(int age) {
        return age >= Constants.MIN_AGE && age <= Constants.MAX_AGE;
    }

    /**
     * Validates consultation fee.
     *
     * @param fee fee to validate
     * @return true if valid
     */
    public static boolean isValidConsultationFee(double fee) {
        return fee > 0;
    }

    /**
     * Validates specialty.
     *
     * @param specialty specialty to validate
     * @return true if valid
     */
    public static boolean isValidSpecialty(String specialty) {
        if (specialty == null) {
            return false;
        }
        return !specialty.trim().isEmpty();
    }

    /**
     * Validates all patient attributes.
     *
     * @param name patient name
     * @param email patient email
     * @param phone patient phone
     * @param age patient age
     * @throws InvalidDataException if any field is invalid
     */
    public static void validatePatient(String name, String email, String phone, int age) throws InvalidDataException {
        if (!isValidName(name)) {
            throw new InvalidDataException("Name must be between " + Constants.MIN_NAME_LENGTH + " and " +
                                           Constants.MAX_NAME_LENGTH + " characters long");
        }
        if (!isValidEmail(email)) {
            throw new InvalidDataException("Invalid email format");
        }
        if (!isValidPhone(phone)) {
            throw new InvalidDataException("Phone number must be between " + Constants.MIN_PHONE_LENGTH + " and " +
                                           Constants.MAX_PHONE_LENGTH + " characters and contain only numbers and" +
                                           " valid separators");
        }
        if (!isValidAge(age)) {
            throw new InvalidDataException("Age must be between " + Constants.MIN_AGE + " and " +
                                           Constants.MAX_AGE + " years");
        }
    }

    /**
     * Validates all doctor attributes.
     *
     * @param name doctor name
     * @param email doctor email
     * @param phone doctor phone
     * @param specialty doctor specialty
     * @param consultationFee doctor consultation fee
     * @throws InvalidDataException if any field is invalid
     */
    public static void validateDoctor(String name, String email, String phone, String specialty, double consultationFee)
            throws InvalidDataException {
        if (!isValidName(name)) {
            throw new InvalidDataException("Name must be between " + Constants.MIN_NAME_LENGTH + " and " +
                                           Constants.MAX_NAME_LENGTH + " characters long");
        }
        if (!isValidEmail(email)) {
            throw new InvalidDataException("Invalid email format");
        }
        if (!isValidPhone(phone)) {
            throw new InvalidDataException("Phone number must be between " + Constants.MIN_PHONE_LENGTH + " and " +
                                           Constants.MAX_PHONE_LENGTH + " characters and contain only numbers and" +
                                           " valid separators");
        }
        if (!isValidSpecialty(specialty)) {
            throw new InvalidDataException("Specialty must not be empty");
        }
        if (!isValidConsultationFee(consultationFee)) {
            throw new InvalidDataException("Consultation fee must be greater than 0");
        }
    }
}
