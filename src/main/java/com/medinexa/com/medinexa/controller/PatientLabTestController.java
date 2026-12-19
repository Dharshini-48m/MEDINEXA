
package com.medinexa.controller;

import com.medinexa.model.Patient;
import com.medinexa.repository.PatientRepository;
import com.medinexa.service.LabTestBookingService;
import com.medinexa.service.LabTestService;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/patient/lab-tests")
public class PatientLabTestController {

    private final LabTestService labTestService;
    private final LabTestBookingService bookingService;
    private final PatientRepository patientRepository;

    public PatientLabTestController(
            LabTestService labTestService,
            LabTestBookingService bookingService,
            PatientRepository patientRepository) {

        this.labTestService = labTestService;
        this.bookingService = bookingService;
        this.patientRepository = patientRepository;
    }

    private Patient getLoggedInPatient(Authentication authentication) {

        if (authentication == null) {
            throw new RuntimeException("Please login first!");
        }

        return patientRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Patient not found!"));
    }

    @GetMapping
    public String viewLabTests(Model model) {

        model.addAttribute("labTests",
                labTestService.getAvailableTests());

        return "patient-lab-tests";
    }

    @PostMapping("/book/{testId}")
    public String bookLabTest(
            @PathVariable Long testId,
            @RequestParam
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate appointmentDate,
            Authentication authentication) {

        Patient patient = getLoggedInPatient(authentication);

        bookingService.bookTest(testId, patient, appointmentDate);

        return "redirect:/patient/lab-tests?success";
    }

    @GetMapping("/my-bookings")
    public String myBookings(
            Authentication authentication,
            Model model) {

        Patient patient = getLoggedInPatient(authentication);

        model.addAttribute("bookings",
                bookingService.getPatientBookings(patient));

        return "patient-lab-bookings";
    }
}
