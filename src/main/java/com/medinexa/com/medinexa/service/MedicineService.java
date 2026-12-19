
package com.medinexa.service;

import com.medinexa.model.Medicine;
import com.medinexa.repository.MedicineRepository;
import com.medinexa.dto.PharmacyBillRequest;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

@Service
public class MedicineService {

    private final MedicineRepository medicineRepository;

    public MedicineService(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    // Add Medicine
    public Medicine addMedicine(Medicine medicine) {
        return medicineRepository.save(medicine);
    }

    // View All Medicines
    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    // Search Medicine
    public List<Medicine> searchMedicine(String name) {
        return medicineRepository.findByNameContainingIgnoreCase(name);
    }

    // Get Medicine By ID
    public Medicine getMedicineById(Long id) {
        return medicineRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Medicine not found!"));
    }

    // Update Medicine
    public Medicine updateMedicine(Long id, Medicine updatedMedicine) {

        Medicine medicine = getMedicineById(id);

        medicine.setName(updatedMedicine.getName());
        medicine.setCategory(updatedMedicine.getCategory());
        medicine.setManufacturer(updatedMedicine.getManufacturer());
        medicine.setPrice(updatedMedicine.getPrice());
        medicine.setStockQuantity(updatedMedicine.getStockQuantity());
        medicine.setExpiryDate(updatedMedicine.getExpiryDate());

        return medicineRepository.save(medicine);
    }

    // Delete Medicine
    public void deleteMedicine(Long id) {
        medicineRepository.deleteById(id);
    }

    // Low Stock Medicines
    public List<Medicine> getLowStockMedicines() {
        return medicineRepository.findByStockQuantityLessThanEqual(10);
    }

    // Expired Medicines
    public List<Medicine> getExpiredMedicines() {
        return medicineRepository.findByExpiryDateBefore(LocalDate.now());
    }

    // PHARMACY BILL - VALIDATE AND REDUCE STOCK
    @Transactional
    public void processPharmacyBill(PharmacyBillRequest request) {

        if (request == null || request.getMedicines() == null
                || request.getMedicines().isEmpty()) {
            throw new RuntimeException("No medicines selected!");
        }

        // Combine duplicate medicine entries
        Map<Long, Integer> quantities = new TreeMap<>();

        for (PharmacyBillRequest.MedicineItem item : request.getMedicines()) {

            if (item.getMedicineId() == null
                    || item.getQuantity() == null
                    || item.getQuantity() <= 0) {
                throw new RuntimeException("Invalid medicine or quantity!");
            }

            quantities.merge(
                    item.getMedicineId(),
                    item.getQuantity(),
                    Math::addExact
            );
        }

        // Validate all medicines
        Map<Long, Medicine> selectedMedicines = new TreeMap<>();

        for (Map.Entry<Long, Integer> entry : quantities.entrySet()) {

            Medicine medicine = medicineRepository
                    .findById(entry.getKey())
                    .orElseThrow(() ->
                            new RuntimeException("Medicine not found!"));

            if (medicine.getExpiryDate() != null
                    && medicine.getExpiryDate().isBefore(LocalDate.now())) {
                throw new RuntimeException(
                        medicine.getName() + " is expired. Billing not allowed!");
            }

            if (medicine.getStockQuantity() == null
                    || medicine.getStockQuantity() < entry.getValue()) {
                throw new RuntimeException(
                        "Insufficient stock for " + medicine.getName());
            }

            selectedMedicines.put(entry.getKey(), medicine);
        }

        // Reduce stock only after all validations succeed
        for (Map.Entry<Long, Integer> entry : quantities.entrySet()) {

            Medicine medicine = selectedMedicines.get(entry.getKey());

            medicine.setStockQuantity(
                    medicine.getStockQuantity() - entry.getValue()
            );

            medicineRepository.save(medicine);
        }
    }
}
