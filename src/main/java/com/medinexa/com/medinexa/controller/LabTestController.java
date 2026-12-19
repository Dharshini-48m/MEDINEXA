
package com.medinexa.controller;

import com.medinexa.model.LabTest;
import com.medinexa.service.LabTestService;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/lab-tests")
public class LabTestController {

    private final LabTestService labTestService;

    public LabTestController(LabTestService labTestService) {
        this.labTestService = labTestService;
    }

    // View All Lab Tests
    @GetMapping
    public String viewLabTests(Model model) {
        model.addAttribute("labTests",
                labTestService.getAllLabTests());
        model.addAttribute("labTest", new LabTest());

        return "lab-tests";
    }

    // Add Lab Test
    @PostMapping("/save")
    public String saveLabTest(@Valid @ModelAttribute("labTest") LabTest labTest,
                              BindingResult result,
                              Model model) {

        if (result.hasErrors()) {
            model.addAttribute("labTests",
                    labTestService.getAllLabTests());
            return "lab-tests";
        }

        labTestService.addLabTest(labTest);

        return "redirect:/admin/lab-tests?success";
    }

    // Delete Lab Test
    @GetMapping("/delete/{id}")
    public String deleteLabTest(@PathVariable Long id) {
        labTestService.deleteLabTest(id);
        return "redirect:/admin/lab-tests?deleted";
    }

    // Search Lab Tests
    @GetMapping("/search")
    public String searchLabTests(@RequestParam String keyword,
                                 Model model) {

        model.addAttribute("labTests",
                labTestService.searchLabTests(keyword));

        model.addAttribute("labTest", new LabTest());

        return "lab-tests";
    }
}
