package com.airtribe.meditrack.core.infrastructure.messaging;

import com.airtribe.meditrack.modules.scheduling.Appointment;

/**
 * Console logger observer for appointment status changes.
 */
public class ConsoleLogger implements AppointmentObserver {
    @Override
    public void onAppointmentStatusChanged(Appointment appointment) {
        System.out.println("\n=== Appointment Status Updated ===");
        System.out.println("Appointment ID: " + appointment.getId());
        System.out.println("New Status: " + appointment.getStatus());
        System.out.println("Date: " + appointment.getFormattedDate());
        System.out.println("==================================\n");
    }
}
