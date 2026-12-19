
package com.medinexa.controller;

import com.medinexa.model.Medicine;
import com.medinexa.service.MedicineService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/medicines")
public class MedicineController {

    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    // View Medicines + Search + Alerts
    @GetMapping
    public String viewMedicines(
            @RequestParam(required = false) String keyword,
            Model model) {

        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("medicines",
                    medicineService.searchMedicine(keyword));
        } else {
            model.addAttribute("medicines",
                    medicineService.getAllMedicines());
        }

        model.addAttribute("keyword", keyword);
        model.addAttribute("medicine", new Medicine());

        model.addAttribute("lowStockMedicines",
                medicineService.getLowStockMedicines());

        model.addAttribute("expiredMedicines",
                medicineService.getExpiredMedicines());

        return "medicines";
    }

    // Add Medicine
    @PostMapping("/add")
    public String addMedicine(@ModelAttribute Medicine medicine) {
        medicineService.addMedicine(medicine);
        return "redirect:/admin/medicines?added";
    }

    // Open Edit Page
    @GetMapping("/edit/{id}")
    public String editMedicine(
            @PathVariable Long id,
            Model model) {

        model.addAttribute("medicine",
                medicineService.getMedicineById(id));

        return "edit-medicine";
    }

    // Update Medicine
    @PostMapping("/update/{id}")
    public String updateMedicine(
            @PathVariable Long id,
            @ModelAttribute Medicine medicine) {

        medicineService.updateMedicine(id, medicine);

        return "redirect:/admin/medicines?updated";
    }

    // Delete Medicine
    @PostMapping("/delete/{id}")
    public String deleteMedicine(@PathVariable Long id) {
        medicineService.deleteMedicine(id);
        return "redirect:/admin/medicines?deleted";
    }
}
