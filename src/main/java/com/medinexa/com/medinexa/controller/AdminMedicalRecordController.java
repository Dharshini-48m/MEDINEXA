
package com.medinexa.controller;

import com.medinexa.model.MedicalRecord;
import com.medinexa.model.Patient;
import com.medinexa.repository.MedicalRecordRepository;
import com.medinexa.repository.PatientRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.time.LocalDate;

@Controller
@RequestMapping("/admin/medical-records")
public class AdminMedicalRecordController {

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;

    public AdminMedicalRecordController(
            MedicalRecordRepository medicalRecordRepository,
            PatientRepository patientRepository) {

        this.medicalRecordRepository = medicalRecordRepository;
        this.patientRepository = patientRepository;
    }

    @GetMapping
    public String showMedicalRecords(Model model) {

        model.addAttribute("patients", patientRepository.findAll());
        model.addAttribute("records", medicalRecordRepository.findAll());
        model.addAttribute("medicalRecord", new MedicalRecord());

        return "admin-medical-records";
    }

    @PostMapping("/save")
    public String saveMedicalRecord(
            @ModelAttribute MedicalRecord medicalRecord,
            @RequestParam Long patientId) {

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found"));

        medicalRecord.setPatient(patient);

        if (medicalRecord.getRecordDate() == null) {
            medicalRecord.setRecordDate(LocalDate.now());
        }

        medicalRecordRepository.save(medicalRecord);

        return "redirect:/admin/medical-records?success";
    }

    @PostMapping("/delete/{id}")
    public String deleteMedicalRecord(@PathVariable Long id) {

        medicalRecordRepository.deleteById(id);

        return "redirect:/admin/medical-records?deleted";
    }
}
