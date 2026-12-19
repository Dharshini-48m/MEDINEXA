package com.medinexa.repository;

import com.medinexa.model.Review;
import com.medinexa.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    List<Review> findByPatient(Patient patient);

    List<Review> findByStatus(String status);

    List<Review> findAllByOrderByCreatedAtDesc();
}