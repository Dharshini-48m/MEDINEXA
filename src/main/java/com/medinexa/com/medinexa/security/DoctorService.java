
package com.medinexa.service;

import com.medinexa.model.Doctor;
import com.medinexa.repository.DoctorRepository;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository doctorRepository;
    private final PasswordEncoder passwordEncoder;

    public DoctorService(
            DoctorRepository doctorRepository,
            PasswordEncoder passwordEncoder) {

        this.doctorRepository = doctorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // Add Doctor
    public Doctor addDoctor(Doctor doctor) {

        if (doctorRepository.existsByEmail(doctor.getEmail())) {
            throw new RuntimeException("Doctor email already exists!");
        }

        if (doctor.getPassword() != null
                && !doctor.getPassword().isBlank()) {

            doctor.setPassword(
                    passwordEncoder.encode(doctor.getPassword())
            );
        }

        return doctorRepository.save(doctor);
    }

    // View All Doctors
    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    // Find Doctor By ID
    public Doctor getDoctorById(Long id) {

        return doctorRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found!")
                );
    }

    // Update Doctor
    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {

        Doctor doctor = getDoctorById(id);

        doctor.setFullName(updatedDoctor.getFullName());
        doctor.setEmail(updatedDoctor.getEmail());
        doctor.setMobile(updatedDoctor.getMobile());
        doctor.setSpecialization(updatedDoctor.getSpecialization());
        doctor.setQualification(updatedDoctor.getQualification());
        doctor.setExperience(updatedDoctor.getExperience());
        doctor.setAvailability(updatedDoctor.getAvailability());

        if (updatedDoctor.getPassword() != null
                && !updatedDoctor.getPassword().isBlank()) {

            doctor.setPassword(
                    passwordEncoder.encode(updatedDoctor.getPassword())
            );
        }

        return doctorRepository.save(doctor);
    }

    // Set Password For Existing Doctor
    public void setDoctorPassword(Long id, String rawPassword) {

        Doctor doctor = getDoctorById(id);

        if (rawPassword == null || rawPassword.isBlank()
                || rawPassword.length() < 6) {

            throw new IllegalArgumentException(
                    "Password must contain at least 6 characters"
            );
        }

        doctor.setPassword(
                passwordEncoder.encode(rawPassword)
        );

        doctorRepository.save(doctor);
    }

    // Delete Doctor
    public void deleteDoctor(Long id) {

        doctorRepository.deleteById(id);
    }
}
