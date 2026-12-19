
package com.medinexa.repository;

import com.medinexa.model.LabTest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabTestRepository extends JpaRepository<LabTest, Long> {

    // Search tests by name
    List<LabTest> findByTestNameContainingIgnoreCase(String testName);

    // Filter tests by category
    List<LabTest> findByCategoryIgnoreCase(String category);

    // Available tests
    List<LabTest> findByAvailableTrue();

}
