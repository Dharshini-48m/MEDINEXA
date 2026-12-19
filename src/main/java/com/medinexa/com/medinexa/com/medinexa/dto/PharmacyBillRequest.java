
package com.medinexa.dto;

import java.util.List;

public class PharmacyBillRequest {

    private List<MedicineItem> medicines;

    public List<MedicineItem> getMedicines() {
        return medicines;
    }

    public void setMedicines(List<MedicineItem> medicines) {
        this.medicines = medicines;
    }

    public static class MedicineItem {

        private Long medicineId;
        private Integer quantity;

        public Long getMedicineId() {
            return medicineId;
        }

        public void setMedicineId(Long medicineId) {
            this.medicineId = medicineId;
        }

        public Integer getQuantity() {
            return quantity;
        }

        public void setQuantity(Integer quantity) {
            this.quantity = quantity;
        }
    }
}
