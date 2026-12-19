
package com.medinexa.controller;

import com.medinexa.model.Patient;
import com.medinexa.service.PatientService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final PatientService patientService;

    public LoginController(PatientService patientService) {
        this.patientService = patientService;
    }

    // Common Login Page
    @GetMapping("/login")
    public String login(
            @RequestParam(value = "role", required = false) String role,
            Model model) {

        model.addAttribute("loginRole", role);

        return "login";
    }

    // Doctor Login - Clear Previous Session
    @GetMapping("/doctor-login")
    public String openDoctorLogin(HttpServletRequest request) {

        if (request.getSession(false) != null) {
            request.getSession(false).invalidate();
        }

        return "redirect:/login?role=doctor";
    }

    // Patient Registration Page
    @GetMapping("/register")
    public String register(Model model) {

        model.addAttribute("patient", new Patient());

        return "register";
    }

    // Save Patient Registration
    @PostMapping("/register")
    public String registerPatient(
            @ModelAttribute("patient") Patient patient,
            Model model) {

        try {

            patientService.registerPatient(patient);

            return "redirect:/login?registered";

        } catch (RuntimeException e) {

            model.addAttribute("error", e.getMessage());

            return "register";
        }
    }
}
