
package com.medinexa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.medinexa.model.Patient;

import java.util.Optional;
import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    Optional<Patient> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Patient> findByFullNameContainingIgnoreCaseOrEmailContainingIgnoreCase(
            String fullName, String email
    );
}
