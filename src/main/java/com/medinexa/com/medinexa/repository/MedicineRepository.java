
package com.medinexa.repository;

import com.medinexa.model.Medicine;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MedicineRepository extends JpaRepository<Medicine, Long> {

    // Search Medicine
    List<Medicine> findByNameContainingIgnoreCase(String name);

    // Low Stock Medicines
    List<Medicine> findByStockQuantityLessThanEqual(Integer quantity);

    // Expired Medicines
    List<Medicine> findByExpiryDateBefore(LocalDate date);

}
