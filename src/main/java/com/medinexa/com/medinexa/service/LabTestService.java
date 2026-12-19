
package com.medinexa.service;

import com.medinexa.model.LabTest;
import com.medinexa.repository.LabTestRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LabTestService {

    private final LabTestRepository labTestRepository;

    public LabTestService(LabTestRepository labTestRepository) {
        this.labTestRepository = labTestRepository;
    }

    // Add Lab Test
    public LabTest addLabTest(LabTest labTest) {
        return labTestRepository.save(labTest);
    }

    // Get All Lab Tests
    public List<LabTest> getAllLabTests() {
        return labTestRepository.findAll();
    }

    // Get Lab Test By ID
    public LabTest getLabTestById(Long id) {
        return labTestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Lab Test not found!"));
    }

    // Search Lab Tests
    public List<LabTest> searchLabTests(String keyword) {
        return labTestRepository
                .findByTestNameContainingIgnoreCase(keyword);
    }

    // Filter By Category
    public List<LabTest> getTestsByCategory(String category) {
        return labTestRepository.findByCategoryIgnoreCase(category);
    }

    // Available Tests
    public List<LabTest> getAvailableTests() {
        return labTestRepository.findByAvailableTrue();
    }

    // Update Lab Test
    public LabTest updateLabTest(Long id, LabTest updatedTest) {

        LabTest test = getLabTestById(id);

        test.setTestName(updatedTest.getTestName());
        test.setCategory(updatedTest.getCategory());
        test.setPrice(updatedTest.getPrice());
        test.setDescription(updatedTest.getDescription());
        test.setAvailable(updatedTest.isAvailable());

        return labTestRepository.save(test);
    }

    // Delete Lab Test
    public void deleteLabTest(Long id) {
        labTestRepository.deleteById(id);
    }
}
