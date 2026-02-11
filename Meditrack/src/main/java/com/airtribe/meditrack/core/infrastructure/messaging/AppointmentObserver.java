package com.airtribe.meditrack.core.infrastructure.messaging;

import com.airtribe.meditrack.modules.scheduling.Appointment;

/**
 * Observer interface for appointment status changes.
 */
public interface AppointmentObserver {
    void onAppointmentStatusChanged(Appointment appointment);
}
