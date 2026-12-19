
package com.medinexa.controller;

import com.medinexa.service.LabTestBookingService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/lab-bookings")
public class AdminLabBookingController {

    private final LabTestBookingService bookingService;

    public AdminLabBookingController(LabTestBookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public String viewBookings(Model model) {
        model.addAttribute("bookings", bookingService.getAllBookings());
        return "admin-lab-bookings";
    }

    @PostMapping("/update-status/{id}")
    public String updateStatus(
            @PathVariable Long id,
            @RequestParam String status) {

        bookingService.updateBookingStatus(id, status);

        return "redirect:/admin/lab-bookings?updated";
    }
}
