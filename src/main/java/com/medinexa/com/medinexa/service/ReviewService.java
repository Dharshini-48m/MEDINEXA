package com.medinexa.service;

import com.medinexa.model.Patient;
import com.medinexa.model.Review;
import com.medinexa.repository.ReviewRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    // Submit patient review
    public Review submitReview(Patient patient, int rating, String comment) {

        if (rating < 1 || rating > 5) {
            throw new RuntimeException("Rating must be between 1 and 5!");
        }

        if (comment == null || comment.trim().isEmpty()) {
            throw new RuntimeException("Please enter your review!");
        }

        Review review = new Review();
        review.setPatient(patient);
        review.setRating(rating);
        review.setComment(comment.trim());
        review.setStatus("PENDING");

        return reviewRepository.save(review);
    }

    // Get all reviews
    public List<Review> getAllReviews() {
        return reviewRepository.findAllByOrderByCreatedAtDesc();
    }

    // Get approved reviews
    public List<Review> getApprovedReviews() {
        return reviewRepository.findByStatus("APPROVED");
    }

    // Get patient reviews
    public List<Review> getPatientReviews(Patient patient) {
        return reviewRepository.findByPatient(patient);
    }

    // Update review status
    public void updateStatus(Long id, String status) {

        if (!status.equals("APPROVED") && !status.equals("REJECTED")) {
            throw new RuntimeException("Invalid review status!");
        }

        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found!"));

        review.setStatus(status);
        reviewRepository.save(review);
    }

    // Delete review
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}