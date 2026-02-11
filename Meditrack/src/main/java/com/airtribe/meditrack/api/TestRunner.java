package com.airtribe.meditrack.api;

import com.airtribe.meditrack.core.common.AppointmentStatus;
import com.airtribe.meditrack.core.common.AppointmentNotFoundException;
import com.airtribe.meditrack.core.common.InvalidDataException;
import com.airtribe.meditrack.core.infrastructure.messaging.AppointmentObserver;
import com.airtribe.meditrack.core.infrastructure.messaging.ConsoleLogger;
import com.airtribe.meditrack.modules.doctor.Doctor;
import com.airtribe.meditrack.modules.doctor.DoctorService;
import com.airtribe.meditrack.modules.patient.Patient;
import com.airtribe.meditrack.modules.patient.PatientService;
import com.airtribe.meditrack.modules.scheduling.*;

import java.time.LocalDateTime;

/**
 * Test runner to demonstrate the MediTrack system.
 */
public class TestRunner {
    public static void main(String[] args) {
        System.out.println("=== MediTrack Clinic Management System ===");
        System.out.println("==========================================\n");

        try {
            // Initialize services
            PatientService patientService = new PatientService();
            DoctorService doctorService = new DoctorService();
            AppointmentService appointmentService = new AppointmentService();
            AppointmentObserver logger = new ConsoleLogger();
            appointmentService.addObserver(logger);

            System.out.println("1. Creating patients...");
            Patient patient1 = patientService.createPatient("John Doe", "john@example.com", "1234567890", 30);
            Patient patient2 = patientService.createPatient("Jane Smith", "jane@example.com", "9876543210", 25);
            System.out.println("   - " + patient1);
            System.out.println("   - " + patient2);
            System.out.println();

            System.out.println("2. Creating doctors...");
            Doctor doctor1 = doctorService.createDoctor("Dr. Smith", "smith@clinic.com", "1112223333", "Cardiologist", 1000.0);
            Doctor doctor2 = doctorService.createDoctor("Dr. Johnson", "johnson@clinic.com", "4445556666", "Pediatrician", 800.0);
            System.out.println("   - " + doctor1);
            System.out.println("   - " + doctor2);
            System.out.println();

            System.out.println("3. Scheduling appointments...");
            LocalDateTime tomorrow = LocalDateTime.now().plusDays(1).withHour(10).withMinute(0).withSecond(0);
            LocalDateTime dayAfter = LocalDateTime.now().plusDays(2).withHour(14).withMinute(30).withSecond(0);
            Appointment appointment1 = appointmentService.createAppointment(patient1.getId(), doctor1.getId(), tomorrow);
            Appointment appointment2 = appointmentService.createAppointment(patient2.getId(), doctor2.getId(), dayAfter);
            System.out.println("   - " + appointment1);
            System.out.println("   - " + appointment2);
            System.out.println();

            System.out.println("4. Confirming appointments...");
            appointment1 = appointmentService.updateAppointmentStatus(appointment1.getId(), AppointmentStatus.CONFIRMED);
            appointment2 = appointmentService.updateAppointmentStatus(appointment2.getId(), AppointmentStatus.CONFIRMED);
            System.out.println();

            System.out.println("5. Deep cloning appointment...");
            Appointment clonedAppointment = (Appointment) appointment1.clone();
            System.out.println("   - Original: " + appointment1);
            System.out.println("   - Cloned: " + clonedAppointment);
            System.out.println("   - Same object? " + (appointment1 == clonedAppointment));
            System.out.println();

            System.out.println("6. Generating bills with different strategies...");
            System.out.println("   - Insurance strategy for appointment 1:");
            BillSummary bill1 = appointmentService.generateBill(appointment1, BillFactory.createBillingStrategy(BillFactory.BillingType.INSURANCE));
            System.out.println("     " + bill1);
            System.out.println();

            System.out.println("   - Cash strategy for appointment 2:");
            BillSummary bill2 = appointmentService.generateBill(appointment2, BillFactory.createBillingStrategy(BillFactory.BillingType.CASH));
            System.out.println("     " + bill2);
            System.out.println();

            System.out.println("7. Completing appointments...");
            appointment1 = appointmentService.updateAppointmentStatus(appointment1.getId(), AppointmentStatus.COMPLETED);
            appointment2 = appointmentService.updateAppointmentStatus(appointment2.getId(), AppointmentStatus.COMPLETED);
            System.out.println();

            System.out.println("=== System Statistics ===");
            System.out.println("Total Patients: " + patientService.getTotalPatients());
            System.out.println("Total Doctors: " + doctorService.getTotalDoctors());
            System.out.println("Total Appointments: " + appointmentService.getTotalAppointments());
            System.out.println("Completed Appointments: " + appointmentService.getCompletedAppointmentsWithBills().size());
            System.out.println("========================\n");

            System.out.println("=== Patient List ===");
            patientService.getPatientsSortedByName().forEach(p -> System.out.println("   - " + p));
            System.out.println();

            System.out.println("=== Doctor List ===");
            doctorService.getDoctorsSortedByFee().forEach(d -> System.out.println("   - " + d));
            System.out.println();

            System.out.println("=== Appointment List ===");
            appointmentService.getAppointmentsSortedByDate().forEach(a -> System.out.println("   - " + a));
            System.out.println();

        } catch (InvalidDataException e) {
            System.err.println("Error: Invalid data - " + e.getMessage());
        } catch (AppointmentNotFoundException e) {
            System.err.println("Error: Appointment not found - " + e.getMessage());
        } catch (CloneNotSupportedException e) {
            System.err.println("Error: Cannot clone object - " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
