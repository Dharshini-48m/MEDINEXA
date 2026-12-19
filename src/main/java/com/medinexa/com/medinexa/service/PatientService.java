
package com.medinexa.service;

import com.medinexa.model.Patient;
import com.medinexa.repository.PatientRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final PasswordEncoder passwordEncoder;

    public PatientService(PatientRepository patientRepository,
                          PasswordEncoder passwordEncoder) {
        this.patientRepository = patientRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Patient registerPatient(Patient patient) {

        if (patientRepository.existsByEmail(patient.getEmail())) {
            throw new RuntimeException("Email already registered!");
        }

        patient.setPassword(
                passwordEncoder.encode(patient.getPassword())
        );

        return patientRepository.save(patient);
    }
}
