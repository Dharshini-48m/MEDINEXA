package com.medinexa.controller;

import com.medinexa.service.ReviewService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/reviews")
public class AdminReviewController {

    private final ReviewService reviewService;

    public AdminReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    // View all patient reviews
    @GetMapping
    public String viewReviews(Model model) {

        model.addAttribute("reviews", reviewService.getAllReviews());

        return "admin-reviews";
    }

    // Approve or reject review
    @PostMapping("/update-status/{id}")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam String status) {

        reviewService.updateStatus(id, status);

        return "redirect:/admin/reviews?updated";
    }

    // Delete review
    @PostMapping("/delete/{id}")
    public String deleteReview(@PathVariable Long id) {

        reviewService.deleteReview(id);

        return "redirect:/admin/reviews?deleted";
    }
}