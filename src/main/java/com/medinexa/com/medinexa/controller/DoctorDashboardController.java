
package com.medinexa.controller;

import com.medinexa.model.Doctor;
import com.medinexa.repository.DoctorRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.security.core.Authentication;

@Controller
public class DoctorDashboardController {

    private final DoctorRepository doctorRepository;

    public DoctorDashboardController(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @GetMapping("/doctor/dashboard")
    public String doctorDashboard(
            Authentication authentication,
            Model model) {

        Doctor doctor = doctorRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        model.addAttribute("doctor", doctor);

        return "doctor-dashboard";
    }
}
