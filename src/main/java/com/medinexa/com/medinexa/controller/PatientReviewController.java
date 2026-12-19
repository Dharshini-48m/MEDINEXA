package com.medinexa.controller;

import com.medinexa.model.Patient;
import com.medinexa.service.ReviewService;
import com.medinexa.repository.PatientRepository;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patient/reviews")
public class PatientReviewController {

    private final ReviewService reviewService;
    private final PatientRepository patientRepository;

    public PatientReviewController(ReviewService reviewService,
                                   PatientRepository patientRepository) {
        this.reviewService = reviewService;
        this.patientRepository = patientRepository;
    }

    private Patient getLoggedInPatient(Authentication authentication) {
        return patientRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("Patient not found!"));
    }

    @GetMapping
    public String reviewPage(Authentication authentication, Model model) {

        Patient patient = getLoggedInPatient(authentication);

        model.addAttribute("reviews",
                reviewService.getPatientReviews(patient));

        return "patient-reviews";
    }

    @PostMapping("/submit")
    public String submitReview(
            @RequestParam int rating,
            @RequestParam String comment,
            Authentication authentication) {

        Patient patient = getLoggedInPatient(authentication);

        reviewService.submitReview(patient, rating, comment);

        return "redirect:/patient/reviews?success";
    }
}