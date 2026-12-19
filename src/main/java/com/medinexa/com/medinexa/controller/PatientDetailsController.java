
package com.medinexa.controller;

import com.medinexa.model.Patient;
import com.medinexa.repository.PatientRepository;
import com.medinexa.repository.AppointmentRepository;
import com.medinexa.repository.MedicalRecordRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class PatientDetailsController {

    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;
    private final MedicalRecordRepository medicalRecordRepository;

    public PatientDetailsController(
            PatientRepository patientRepository,
            AppointmentRepository appointmentRepository,
            MedicalRecordRepository medicalRecordRepository) {

        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
        this.medicalRecordRepository = medicalRecordRepository;
    }

    @GetMapping("/admin/patients/{id}")
    public String viewPatientDetails(
            @PathVariable Long id,
            Model model) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Patient not found: " + id));

        model.addAttribute("patient", patient);

        model.addAttribute(
                "appointments",
                appointmentRepository.findByPatient(patient)
        );

        model.addAttribute(
                "medicalRecords",
                medicalRecordRepository.findByPatient(patient)
        );

        return "patient-details";
    }
}
