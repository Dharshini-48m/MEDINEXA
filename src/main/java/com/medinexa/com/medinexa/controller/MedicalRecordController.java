
package com.medinexa.controller;

import com.medinexa.model.Patient;
import com.medinexa.repository.PatientRepository;
import com.medinexa.service.MedicalRecordService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.security.core.Authentication;

@Controller
public class MedicalRecordController {

    private final MedicalRecordService medicalRecordService;
    private final PatientRepository patientRepository;

    public MedicalRecordController(
            MedicalRecordService medicalRecordService,
            PatientRepository patientRepository) {

        this.medicalRecordService = medicalRecordService;
        this.patientRepository = patientRepository;
    }

    @GetMapping("/patient/medical-records")
    public String viewMedicalRecords(
            Authentication authentication,
            Model model) {

        Patient patient = patientRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        model.addAttribute(
                "records",
                medicalRecordService.getPatientRecords(patient)
        );

        return "medical-records";
    }
}
