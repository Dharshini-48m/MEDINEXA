
package com.medinexa.controller;

import com.medinexa.repository.AppointmentRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminAppointmentController {

    private final AppointmentRepository appointmentRepository;

    public AdminAppointmentController(
            AppointmentRepository appointmentRepository) {
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping("/admin/appointments")
    public String showAppointments(Model model) {

        model.addAttribute(
                "appointments",
                appointmentRepository.findAll()
        );

        return "admin-appointments";
    }
}
