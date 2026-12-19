package com.medinexa.service;

import com.medinexa.model.ContactMessage;
import com.medinexa.repository.ContactMessageRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactMessageService {

    private final ContactMessageRepository repository;

    public ContactMessageService(ContactMessageRepository repository) {
        this.repository = repository;
    }

    public ContactMessage saveMessage(String fullName, String email,
                                      String subject, String message) {

        if (fullName == null || fullName.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || subject == null || subject.trim().isEmpty()
                || message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("All fields are required.");
        }

        ContactMessage contactMessage = new ContactMessage();

        contactMessage.setFullName(fullName.trim());
        contactMessage.setEmail(email.trim());
        contactMessage.setSubject(subject.trim());
        contactMessage.setMessage(message.trim());

        return repository.save(contactMessage);
    }

    public List<ContactMessage> getAllMessages() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    public void deleteMessage(Long id) {
        repository.deleteById(id);
    }

    public void markAsRead(Long id) {
        ContactMessage msg = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));

        msg.setStatus("READ");
        repository.save(msg);
    }
}