
package com.medinexa.controller;

import com.medinexa.model.Appointment;
import com.medinexa.model.Patient;
import com.medinexa.repository.PatientRepository;
import com.medinexa.repository.DoctorRepository;
import com.medinexa.service.AppointmentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

@Controller
@RequestMapping("/patient")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    public AppointmentController(
            AppointmentService appointmentService,
            PatientRepository patientRepository,
            DoctorRepository doctorRepository) {

        this.appointmentService = appointmentService;
        this.patientRepository = patientRepository;
        this.doctorRepository = doctorRepository;
    }

    @GetMapping("/book-appointment")
    public String showBookingForm(Model model) {

        model.addAttribute("appointment", new Appointment());
        model.addAttribute("doctors", doctorRepository.findAll());

        return "book-appointment";
    }

    @PostMapping("/book-appointment")
    public String bookAppointment(
            @ModelAttribute Appointment appointment,
            Authentication authentication) {

        Patient patient = patientRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        appointment.setPatient(patient);

        appointment.setDoctor(
                doctorRepository.findById(appointment.getDoctor().getId())
                        .orElseThrow(() -> new RuntimeException("Doctor not found"))
        );

        appointmentService.bookAppointment(appointment);

        return "redirect:/patient/appointments?success";
    }

    @GetMapping("/appointments")
    public String viewAppointments(
            Authentication authentication,
            Model model) {

        Patient patient = patientRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        model.addAttribute(
                "appointments",
                appointmentService.getPatientAppointments(patient)
        );

        return "my-appointments";
    }
}
