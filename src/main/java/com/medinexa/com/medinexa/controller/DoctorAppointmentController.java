
package com.medinexa.controller;

import com.medinexa.model.Doctor;
import com.medinexa.model.Appointment;
import com.medinexa.repository.DoctorRepository;
import com.medinexa.repository.AppointmentRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.security.core.Authentication;

@Controller
public class DoctorAppointmentController {

    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    public DoctorAppointmentController(
            DoctorRepository doctorRepository,
            AppointmentRepository appointmentRepository) {

        this.doctorRepository = doctorRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping("/doctor/appointments")
    public String viewDoctorAppointments(
            Authentication authentication,
            Model model) {

        Doctor doctor = doctorRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        model.addAttribute(
                "appointments",
                appointmentRepository.findByDoctor(doctor)
        );

        model.addAttribute("doctor", doctor);

        return "doctor-appointments";
    }

    @PostMapping("/doctor/appointments/update/{id}")
    public String updateAppointmentStatus(
            @PathVariable Long id,
            @RequestParam String status,
            Authentication authentication) {

        Doctor doctor = doctorRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        Appointment appointment = appointmentRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Appointment not found"));

        // Ensure this appointment belongs to the logged-in doctor
        if (!appointment.getDoctor().getId().equals(doctor.getId())) {
            throw new RuntimeException("Unauthorized appointment access");
        }

        if (!status.equals("ACCEPTED") && !status.equals("REJECTED")) {
            throw new IllegalArgumentException("Invalid appointment status");
        }

        if (!"PENDING".equals(appointment.getStatus())) {
            return "redirect:/doctor/appointments?alreadyUpdated";
        }

        appointment.setStatus(status);
        appointmentRepository.save(appointment);

        return "redirect:/doctor/appointments?updated";
    }
}
