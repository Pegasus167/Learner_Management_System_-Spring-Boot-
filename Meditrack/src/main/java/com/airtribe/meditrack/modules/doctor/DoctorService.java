package com.airtribe.meditrack.modules.doctor;

import com.airtribe.meditrack.core.common.InvalidDataException;
import com.airtribe.meditrack.core.infrastructure.persistence.IdGenerator;
import com.airtribe.meditrack.core.infrastructure.persistence.Validator;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Doctor service class handling business logic for doctors.
 */
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public DoctorService() {
        this.doctorRepository = DoctorRepository.getInstance();
    }

    /**
     * Creates a new doctor.
     *
     * @param name doctor name
     * @param email doctor email
     * @param phone doctor phone
     * @param specialty doctor specialty
     * @param consultationFee doctor consultation fee
     * @return created doctor
     * @throws InvalidDataException if any field is invalid
     */
    public Doctor createDoctor(String name, String email, String phone, String specialty, double consultationFee)
            throws InvalidDataException {
        Validator.validateDoctor(name, email, phone, specialty, consultationFee);
        int id = IdGenerator.generateDoctorId();
        Doctor doctor = new Doctor(id, name, email, phone, specialty, consultationFee);
        doctorRepository.add(doctor);
        return doctor;
    }

    /**
     * Gets doctor by ID.
     *
     * @param id doctor ID
     * @return optional doctor
     */
    public Optional<Doctor> getDoctorById(int id) {
        return doctorRepository.findFirst(doctor -> doctor.getId() == id);
    }

    /**
     * Gets all doctors.
     *
     * @return list of all doctors
     */
    public List<Doctor> getAllDoctors() {
        return doctorRepository.getAll();
    }

    /**
     * Updates a doctor.
     *
     * @param doctor doctor to update
     * @return updated doctor
     * @throws InvalidDataException if any field is invalid
     */
    public Doctor updateDoctor(Doctor doctor) throws InvalidDataException {
        Validator.validateDoctor(doctor.getName(), doctor.getEmail(), doctor.getPhone(),
                doctor.getSpecialty(), doctor.getConsultationFee());
        doctorRepository.update(doctor);
        return doctor;
    }

    /**
     * Deletes a doctor.
     *
     * @param doctor doctor to delete
     * @return true if deleted
     */
    public boolean deleteDoctor(Doctor doctor) {
        return doctorRepository.remove(doctor);
    }

    /**
     * Finds doctors by name (partial match).
     *
     * @param name name to search for
     * @return list of matching doctors
     */
    public List<Doctor> findDoctorsByName(String name) {
        String searchTerm = name.toLowerCase().trim();
        return doctorRepository.findAll(doctor ->
                doctor.getName().toLowerCase().contains(searchTerm));
    }

    /**
     * Finds doctors by specialty.
     *
     * @param specialty specialty to search for
     * @return list of matching doctors
     */
    public List<Doctor> findDoctorsBySpecialty(String specialty) {
        String searchTerm = specialty.toLowerCase().trim();
        return doctorRepository.findAll(doctor ->
                doctor.getSpecialty().toLowerCase().contains(searchTerm));
    }

    /**
     * Counts total number of doctors.
     *
     * @return number of doctors
     */
    public long getTotalDoctors() {
        return doctorRepository.getAll().size();
    }

    /**
     * Gets doctors sorted by consultation fee.
     *
     * @return sorted list of doctors
     */
    public List<Doctor> getDoctorsSortedByFee() {
        return doctorRepository.getAll().stream()
                .sorted((d1, d2) -> Double.compare(d1.getConsultationFee(), d2.getConsultationFee()))
                .collect(Collectors.toList());
    }

    /**
     * Gets doctors sorted by name.
     *
     * @return sorted list of doctors
     */
    public List<Doctor> getDoctorsSortedByName() {
        return doctorRepository.getAll().stream()
                .sorted((d1, d2) -> d1.getName().compareToIgnoreCase(d2.getName()))
                .collect(Collectors.toList());
    }
}
