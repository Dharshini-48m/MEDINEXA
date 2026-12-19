
package com.medinexa.repository;

import com.medinexa.model.MedicalRecord;
import com.medinexa.model.Patient;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MedicalRecordRepository
        extends JpaRepository<MedicalRecord, Long> {

    List<MedicalRecord> findByPatient(Patient patient);
}
