
package com.medinexa.config;

import com.medinexa.model.Admin;
import com.medinexa.repository.AdminRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminDataInitializer implements CommandLineRunner {

    private final AdminRepository adminRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminDataInitializer(
            AdminRepository adminRepository,
            PasswordEncoder passwordEncoder) {

        this.adminRepository = adminRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        String email = System.getenv("MEDINEXA_ADMIN_EMAIL");
        String password = System.getenv("MEDINEXA_ADMIN_PASSWORD");

        if (email == null || email.isBlank()
                || password == null || password.isBlank()) {

            System.out.println("Admin setup skipped: environment variables missing.");
            return;
        }

        Admin admin = adminRepository.findByEmail(email)
                .orElseGet(Admin::new);

        admin.setFullName("MEDINEXA Administrator");
        admin.setEmail(email);
        admin.setPassword(passwordEncoder.encode(password));

        adminRepository.save(admin);

        System.out.println("MEDINEXA Admin account created/updated successfully!");
    }
}
