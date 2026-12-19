package com.medinexa.controller;

import com.medinexa.service.ContactMessageService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ContactController {

    private final ContactMessageService contactMessageService;

    public ContactController(ContactMessageService contactMessageService) {
        this.contactMessageService = contactMessageService;
    }

    @PostMapping("/contact/send")
    public String sendMessage(
            @RequestParam String fullName,
            @RequestParam String email,
            @RequestParam String subject,
            @RequestParam String message) {

        try {
            contactMessageService.saveMessage(
                    fullName, email, subject, message
            );

            return "redirect:/contact?success";

        } catch (IllegalArgumentException e) {
            return "redirect:/contact?error";
        }
    }
}