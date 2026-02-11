package com.airtribe.meditrack.modules.scheduling;

import com.airtribe.meditrack.core.common.AppointmentStatus;
import com.airtribe.meditrack.core.common.Constants;
import com.airtribe.meditrack.core.infrastructure.persistence.DataStore;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

/**
 * Appointment repository extending DataStore.
 */
public class AppointmentRepository extends DataStore<Appointment> {
    private static AppointmentRepository instance;
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private AppointmentRepository() {
        super(Constants.APPOINTMENTS_FILE, Arrays.asList("id", "patientId", "doctorId", "appointmentDate", "status"));
    }

    public static synchronized AppointmentRepository getInstance() {
        if (instance == null) {
            instance = new AppointmentRepository();
        }
        return instance;
    }

    @Override
    protected Appointment fromCSV(List<String> row) {
        if (row.size() < 5) {
            return null;
        }
        try {
            int id = Integer.parseInt(row.get(0));
            int patientId = Integer.parseInt(row.get(1));
            int doctorId = Integer.parseInt(row.get(2));
            LocalDateTime appointmentDate = LocalDateTime.parse(row.get(3), formatter);
            AppointmentStatus status = AppointmentStatus.valueOf(row.get(4));

            Appointment appointment = new Appointment(id, patientId, doctorId, appointmentDate);
            appointment.setStatus(status);
            return appointment;
        } catch (Exception e) {
            System.err.println("Error parsing Appointment from CSV: " + row);
            return null;
        }
    }

    @Override
    protected List<String> toCSV(Appointment appointment) {
        return Arrays.asList(
                String.valueOf(appointment.getId()),
                String.valueOf(appointment.getPatientId()),
                String.valueOf(appointment.getDoctorId()),
                appointment.getAppointmentDate().format(formatter),
                appointment.getStatus().name()
        );
    }

    @Override
    protected int findIndex(Appointment appointment) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == appointment.getId()) {
                return i;
            }
        }
        return -1;
    }
}
