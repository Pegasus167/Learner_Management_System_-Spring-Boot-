package com.airtribe.meditrack.modules.patient;

import com.airtribe.meditrack.core.common.InvalidDataException;
import com.airtribe.meditrack.core.infrastructure.persistence.IdGenerator;
import com.airtribe.meditrack.core.infrastructure.persistence.Validator;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Patient service class handling business logic for patients.
 */
public class PatientService {
    private final PatientRepository patientRepository;

    public PatientService() {
        this.patientRepository = PatientRepository.getInstance();
    }

    /**
     * Creates a new patient.
     *
     * @param name patient name
     * @param email patient email
     * @param phone patient phone
     * @param age patient age
     * @return created patient
     * @throws InvalidDataException if any field is invalid
     */
    public Patient createPatient(String name, String email, String phone, int age) throws InvalidDataException {
        Validator.validatePatient(name, email, phone, age);
        int id = IdGenerator.generatePatientId();
        Patient patient = new Patient(id, name, email, phone, age);
        patientRepository.add(patient);
        return patient;
    }

    /**
     * Gets patient by ID.
     *
     * @param id patient ID
     * @return optional patient
     */
    public Optional<Patient> getPatientById(int id) {
        return patientRepository.findFirst(patient -> patient.getId() == id);
    }

    /**
     * Gets all patients.
     *
     * @return list of all patients
     */
    public List<Patient> getAllPatients() {
        return patientRepository.getAll();
    }

    /**
     * Updates a patient.
     *
     * @param patient patient to update
     * @return updated patient
     * @throws InvalidDataException if any field is invalid
     */
    public Patient updatePatient(Patient patient) throws InvalidDataException {
        Validator.validatePatient(patient.getName(), patient.getEmail(), patient.getPhone(), patient.getAge());
        patientRepository.update(patient);
        return patient;
    }

    /**
     * Deletes a patient.
     *
     * @param patient patient to delete
     * @return true if deleted
     */
    public boolean deletePatient(Patient patient) {
        return patientRepository.remove(patient);
    }

    /**
     * Finds patients by name (partial match).
     *
     * @param name name to search for
     * @return list of matching patients
     */
    public List<Patient> findPatientsByName(String name) {
        String searchTerm = name.toLowerCase().trim();
        return patientRepository.findAll(patient ->
                patient.getName().toLowerCase().contains(searchTerm));
    }

    /**
     * Finds patients by age range.
     *
     * @param minAge minimum age
     * @param maxAge maximum age
     * @return list of matching patients
     */
    public List<Patient> findPatientsByAgeRange(int minAge, int maxAge) {
        return patientRepository.findAll(patient ->
                patient.getAge() >= minAge && patient.getAge() <= maxAge);
    }

    /**
     * Counts total number of patients.
     *
     * @return number of patients
     */
    public long getTotalPatients() {
        return patientRepository.getAll().size();
    }

    /**
     * Gets patients sorted by name.
     *
     * @return sorted list of patients
     */
    public List<Patient> getPatientsSortedByName() {
        return patientRepository.getAll().stream()
                .sorted((p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName()))
                .collect(Collectors.toList());
    }
}
