package com.airtribe.meditrack.modules.patient;

import com.airtribe.meditrack.core.common.Constants;
import com.airtribe.meditrack.core.infrastructure.persistence.DataStore;

import java.util.Arrays;
import java.util.List;

/**
 * Patient repository extending DataStore.
 */
public class PatientRepository extends DataStore<Patient> {
    private static PatientRepository instance;

    private PatientRepository() {
        super(Constants.PATIENTS_FILE, Arrays.asList("id", "name", "email", "phone", "age"));
    }

    public static synchronized PatientRepository getInstance() {
        if (instance == null) {
            instance = new PatientRepository();
        }
        return instance;
    }

    @Override
    protected Patient fromCSV(List<String> row) {
        if (row.size() < 5) {
            return null;
        }
        try {
            int id = Integer.parseInt(row.get(0));
            String name = row.get(1);
            String email = row.get(2);
            String phone = row.get(3);
            int age = Integer.parseInt(row.get(4));
            return new Patient(id, name, email, phone, age);
        } catch (NumberFormatException e) {
            System.err.println("Error parsing Patient from CSV: " + row);
            return null;
        }
    }

    @Override
    protected List<String> toCSV(Patient patient) {
        return Arrays.asList(
                String.valueOf(patient.getId()),
                patient.getName(),
                patient.getEmail(),
                patient.getPhone(),
                String.valueOf(patient.getAge())
        );
    }

    @Override
    protected int findIndex(Patient patient) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).getId() == patient.getId()) {
                return i;
            }
        }
        return -1;
    }
}
