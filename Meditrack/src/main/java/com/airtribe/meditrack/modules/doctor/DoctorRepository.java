package com.airtribe.meditrack.modules.doctor;

import com.airtribe.meditrack.core.common.Constants;
import com.airtribe.meditrack.core.infrastructure.persistence.DataStore;

import java.util.Arrays;
import java.util.List;

/**
 * Doctor repository extending DataStore.
 */
public class DoctorRepository extends DataStore<Doctor> {
    private static DoctorRepository instance;

    private DoctorRepository() {
        super(Constants.DOCTORS_FILE, Arrays.asList("id", "name", "email", "phone", "specialty", "consultationFee"));
    }

    public static synchronized DoctorRepository getInstance() {
        if (instance == null) {
            instance = new DoctorRepository();
        }
        return instance;
    }

    @Override
    protected Doctor fromCSV(List<String> row) {
        if (row.size() < 6) {
            return null;
        }
        try {
            int id = Integer.parseInt(row.get(0));
            String name = row.get(1);
            String email = row.get(2);
            String phone = row.get(3);
            String specialty = row.get(4);
            double consultationFee = Double.parseDouble(row.get(5));
            return new Doctor(id, name, email, phone, specialty, consultationFee);
        } catch (NumberFormatException e) {
            System.err.println("Error parsing Doctor from CSV: " + row);
            return null;
        }
    }

    @Override
    protected List<String> toCSV(Doctor doctor) {
        return Arrays.asList(
                String.valueOf(doctor.getId()),
                doctor.getName(),
                doctor.getEmail(),
                doctor.getPhone(),
                doctor.getSpecialty(),
                String.format("%.2f", doctor.getConsultationFee())
        );
    }

    @Override
    protected int findIndex(Doctor doctor) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == doctor.getId()) {
                return i;
            }
        }
        return -1;
    }
}
