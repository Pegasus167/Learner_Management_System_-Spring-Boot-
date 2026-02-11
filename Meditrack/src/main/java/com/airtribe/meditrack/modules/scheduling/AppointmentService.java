package com.airtribe.meditrack.modules.scheduling;

import com.airtribe.meditrack.core.common.AppointmentNotFoundException;
import com.airtribe.meditrack.core.common.AppointmentStatus;
import com.airtribe.meditrack.core.infrastructure.messaging.AppointmentObserver;
import com.airtribe.meditrack.core.infrastructure.persistence.IdGenerator;
import com.airtribe.meditrack.modules.doctor.Doctor;
import com.airtribe.meditrack.modules.doctor.DoctorService;
import com.airtribe.meditrack.modules.patient.Patient;
import com.airtribe.meditrack.modules.patient.PatientService;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Appointment service class handling business logic for appointments.
 */
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientService patientService;
    private final DoctorService doctorService;
    private final List<AppointmentObserver> observers = new ArrayList<>();

    public AppointmentService() {
        this.appointmentRepository = AppointmentRepository.getInstance();
        this.patientService = new PatientService();
        this.doctorService = new DoctorService();
    }

    /**
     * Adds an observer.
     *
     * @param observer observer to add
     */
    public void addObserver(AppointmentObserver observer) {
        observers.add(observer);
    }

    /**
     * Removes an observer.
     *
     * @param observer observer to remove
     */
    public void removeObserver(AppointmentObserver observer) {
        observers.remove(observer);
    }

    /**
     * Notifies all observers of appointment status change.
     *
     * @param appointment appointment that changed
     */
    private void notifyObservers(Appointment appointment) {
        observers.forEach(observer -> observer.onAppointmentStatusChanged(appointment));
    }

    /**
     * Creates a new appointment.
     *
     * @param patientId patient ID
     * @param doctorId doctor ID
     * @param appointmentDate appointment date
     * @return created appointment
     */
    public Appointment createAppointment(int patientId, int doctorId, LocalDateTime appointmentDate) {
        int id = IdGenerator.generateAppointmentId();
        Appointment appointment = new Appointment(id, patientId, doctorId, appointmentDate);
        appointmentRepository.add(appointment);
        return appointment;
    }

    /**
     * Gets appointment by ID.
     *
     * @param id appointment ID
     * @return optional appointment
     */
    public Optional<Appointment> getAppointmentById(int id) {
        return appointmentRepository.findFirst(appointment -> appointment.getId() == id);
    }

    /**
     * Gets all appointments.
     *
     * @return list of all appointments
     */
    public List<Appointment> getAllAppointments() {
        return appointmentRepository.getAll();
    }

    /**
     * Updates appointment status.
     *
     * @param id appointment ID
     * @param status new status
     * @return updated appointment
     * @throws AppointmentNotFoundException if appointment not found
     */
    public Appointment updateAppointmentStatus(int id, AppointmentStatus status) throws AppointmentNotFoundException {
        Optional<Appointment> optionalAppointment = getAppointmentById(id);
        if (optionalAppointment.isEmpty()) {
            throw new AppointmentNotFoundException("Appointment not found with ID: " + id);
        }

        Appointment appointment = optionalAppointment.get();
        appointment.setStatus(status);
        appointmentRepository.update(appointment);
        notifyObservers(appointment);

        return appointment;
    }

    /**
     * Deletes an appointment.
     *
     * @param appointment appointment to delete
     * @return true if deleted
     */
    public boolean deleteAppointment(Appointment appointment) {
        return appointmentRepository.remove(appointment);
    }

    /**
     * Gets appointments for a patient.
     *
     * @param patientId patient ID
     * @return list of appointments
     */
    public List<Appointment> getAppointmentsByPatient(int patientId) {
        return appointmentRepository.findAll(appointment -> appointment.getPatientId() == patientId);
    }

    /**
     * Gets appointments for a doctor.
     *
     * @param doctorId doctor ID
     * @return list of appointments
     */
    public List<Appointment> getAppointmentsByDoctor(int doctorId) {
        return appointmentRepository.findAll(appointment -> appointment.getDoctorId() == doctorId);
    }

    /**
     * Gets appointments by status.
     *
     * @param status status to search for
     * @return list of appointments
     */
    public List<Appointment> getAppointmentsByStatus(AppointmentStatus status) {
        return appointmentRepository.findAll(appointment -> appointment.getStatus() == status);
    }

    /**
     * Generates a bill for an appointment.
     *
     * @param appointment appointment
     * @param strategy billing strategy
     * @return bill summary
     */
    public BillSummary generateBill(Appointment appointment, BillingStrategy strategy) {
        Optional<Doctor> optionalDoctor = doctorService.getDoctorById(appointment.getDoctorId());
        if (optionalDoctor.isEmpty()) {
            return null;
        }

        Doctor doctor = optionalDoctor.get();
        double consultationFee = doctor.getConsultationFee();
        double finalAmount = strategy.calculateBill(consultationFee);

        int billId = IdGenerator.generateBillId();
        BillSummary bill = new BillSummary(
                billId,
                appointment.getId(),
                appointment.getPatientId(),
                appointment.getDoctorId(),
                consultationFee,
                finalAmount,
                strategy.getStrategyName(),
                LocalDateTime.now()
        );

        appointment.setBill(bill);
        appointment.setBillingStrategy(strategy);
        appointmentRepository.update(appointment);

        return bill;
    }

    /**
     * Gets completed appointments with bills.
     *
     * @return list of completed appointments with bills
     */
    public List<Appointment> getCompletedAppointmentsWithBills() {
        return appointmentRepository.findAll(appointment ->
                appointment.getStatus() == AppointmentStatus.COMPLETED &&
                appointment.getBill() != null);
    }

    /**
     * Counts total number of appointments.
     *
     * @return number of appointments
     */
    public long getTotalAppointments() {
        return appointmentRepository.getAll().size();
    }

    /**
     * Gets appointments sorted by date.
     *
     * @return sorted list of appointments
     */
    public List<Appointment> getAppointmentsSortedByDate() {
        return appointmentRepository.getAll().stream()
                .sorted((a1, a2) -> a1.getAppointmentDate().compareTo(a2.getAppointmentDate()))
                .collect(Collectors.toList());
    }
}
