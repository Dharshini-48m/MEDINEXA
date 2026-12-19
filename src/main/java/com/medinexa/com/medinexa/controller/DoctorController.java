
package com.medinexa.controller;

import com.medinexa.model.Doctor;
import com.medinexa.service.DoctorService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/doctors")
public class DoctorController {

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // View All Doctors
    @GetMapping
    public String viewDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "doctors";
    }

    // Add Doctor Form
    @GetMapping("/add")
    public String addDoctorForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "add-doctor";
    }

    // Save Doctor
    @PostMapping("/save")
    public String saveDoctor(
            @Valid @ModelAttribute("doctor") Doctor doctor,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            return "add-doctor";
        }

        try {
            doctorService.addDoctor(doctor);
            return "redirect:/admin/doctors?success";

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "add-doctor";
        }
    }

    // Set Password Form
    @GetMapping("/set-password/{id}")
    public String setPasswordForm(
            @PathVariable Long id,
            Model model) {

        Doctor doctor = doctorService.getDoctorById(id);

        model.addAttribute("doctor", doctor);

        return "doctor-set-password";
    }

    // Save Doctor Password
    @PostMapping("/set-password/{id}")
    public String saveDoctorPassword(
            @PathVariable Long id,
            @RequestParam String password,
            Model model) {

        try {
            doctorService.setDoctorPassword(id, password);

            return "redirect:/admin/doctors?passwordUpdated";

        } catch (RuntimeException e) {

            model.addAttribute(
                    "doctor",
                    doctorService.getDoctorById(id)
            );

            model.addAttribute("error", e.getMessage());

            return "doctor-set-password";
        }
    }

    // Delete Doctor
    @GetMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {

        doctorService.deleteDoctor(id);

        return "redirect:/admin/doctors";
    }
}
