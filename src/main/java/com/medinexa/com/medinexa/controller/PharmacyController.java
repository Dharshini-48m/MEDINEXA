
package com.medinexa.controller;

import com.medinexa.model.Medicine;
import com.medinexa.service.MedicineService;
import com.medinexa.dto.PharmacyBillRequest;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@Controller
public class PharmacyController {

    private final MedicineService medicineService;

    public PharmacyController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    // Pharmacy Page
    @GetMapping("/admin/pharmacy")
    public String pharmacyPage() {
        return "pharmacy";
    }

    // Search medicines from database
    @GetMapping("/admin/pharmacy/search-medicines")
    @ResponseBody
    public List<Medicine> searchMedicines(
            @RequestParam String keyword) {

        return medicineService.searchMedicine(keyword);
    }

    // Generate Bill and Reduce Stock
    @PostMapping("/admin/pharmacy/generate-bill")
    @ResponseBody
    public ResponseEntity<?> generateBill(
            @RequestBody PharmacyBillRequest request) {

        try {
            medicineService.processPharmacyBill(request);

            return ResponseEntity.ok(
                    Map.of(
                            "message",
                            "Bill generated and stock updated successfully!"
                    )
            );

        } catch (RuntimeException e) {

            return ResponseEntity.badRequest().body(
                    Map.of("message", e.getMessage())
            );
        }
    }
}
