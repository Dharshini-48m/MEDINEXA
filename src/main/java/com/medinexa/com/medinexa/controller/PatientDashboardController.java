
package com.medinexa.controller;

import com.medinexa.model.Patient;
import com.medinexa.repository.PatientRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;

@Controller
public class PatientDashboardController {

    private final PatientRepository patientRepository;

    public PatientDashboardController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @GetMapping("/patient/dashboard")
    public String patientDashboard(Authentication authentication, Model model) {

        Patient patient = patientRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        model.addAttribute("patient", patient);

        return "patient-dashboard";
    }
}
