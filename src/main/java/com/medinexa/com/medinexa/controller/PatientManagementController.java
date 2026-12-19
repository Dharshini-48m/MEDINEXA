
package com.medinexa.controller;

import com.medinexa.model.Patient;
import com.medinexa.repository.PatientRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class PatientManagementController {

    private final PatientRepository patientRepository;

    public PatientManagementController(
            PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @GetMapping("/admin/patients")
    public String viewPatients(
            @RequestParam(required = false) String keyword,
            Model model) {

        List<Patient> patients;

        if (keyword != null && !keyword.trim().isEmpty()) {

            patients = patientRepository
                    .findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
                            keyword.trim(), keyword.trim());

        } else {

            patients = patientRepository.findAll();
        }

        model.addAttribute("patients", patients);
        model.addAttribute("keyword", keyword);
        model.addAttribute("totalPatients", patients.size());

        return "patient-management";
    }
}
