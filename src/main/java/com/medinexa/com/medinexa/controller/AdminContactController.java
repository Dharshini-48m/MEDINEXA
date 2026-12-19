package com.medinexa.controller;

import com.medinexa.service.ContactMessageService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/contact-messages")
public class AdminContactController {

    private final ContactMessageService contactMessageService;

    public AdminContactController(ContactMessageService contactMessageService) {
        this.contactMessageService = contactMessageService;
    }

    @GetMapping
    public String viewMessages(Model model) {

        model.addAttribute(
                "messages",
                contactMessageService.getAllMessages()
        );

        return "admin-contact-messages";
    }

    @PostMapping("/read/{id}")
    public String markAsRead(@PathVariable Long id) {

        contactMessageService.markAsRead(id);

        return "redirect:/admin/contact-messages?updated";
    }

    @PostMapping("/delete/{id}")
    public String deleteMessage(@PathVariable Long id) {

        contactMessageService.deleteMessage(id);

        return "redirect:/admin/contact-messages?deleted";
    }
}