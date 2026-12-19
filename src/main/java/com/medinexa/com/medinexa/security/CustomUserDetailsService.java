
package com.medinexa.security;

import com.medinexa.model.Patient;
import com.medinexa.model.Admin;
import com.medinexa.model.Doctor;

import com.medinexa.repository.PatientRepository;
import com.medinexa.repository.AdminRepository;
import com.medinexa.repository.DoctorRepository;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final PatientRepository patientRepository;
    private final AdminRepository adminRepository;
    private final DoctorRepository doctorRepository;

    public CustomUserDetailsService(
            PatientRepository patientRepository,
            AdminRepository adminRepository,
            DoctorRepository doctorRepository) {

        this.patientRepository = patientRepository;
        this.adminRepository = adminRepository;
        this.doctorRepository = doctorRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email)
            throws UsernameNotFoundException {

        System.out.println("LOGIN EMAIL: " + email);

        // Check Admin
        Admin admin = adminRepository.findByEmail(email).orElse(null);

        System.out.println("ADMIN FOUND: " + (admin != null));

        if (admin != null) {

            System.out.println("LOGIN ROLE: ADMIN");

            return User.builder()
                    .username(admin.getEmail())
                    .password(admin.getPassword())
                    .roles("ADMIN")
                    .build();
        }

        // Check Doctor
        Doctor doctor = doctorRepository.findByEmail(email).orElse(null);

        if (doctor != null) {

            if (doctor.getPassword() == null
                    || doctor.getPassword().isBlank()) {

                throw new UsernameNotFoundException(
                        "Doctor account password is not configured"
                );
            }

            System.out.println("LOGIN ROLE: DOCTOR");

            return User.builder()
                    .username(doctor.getEmail())
                    .password(doctor.getPassword())
                    .roles("DOCTOR")
                    .build();
        }

        // Check Patient
        Patient patient = patientRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        System.out.println("LOGIN ROLE: PATIENT");

        return User.builder()
                .username(patient.getEmail())
                .password(patient.getPassword())
                .roles("PATIENT")
                .build();
    }
}
