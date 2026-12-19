
package com.medinexa.service;

import com.medinexa.model.MedicalRecord;
import com.medinexa.model.Patient;
import com.medinexa.repository.MedicalRecordRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;

    public MedicalRecordService(
            MedicalRecordRepository medicalRecordRepository) {
        this.medicalRecordRepository = medicalRecordRepository;
    }

    public List<MedicalRecord> getPatientRecords(Patient patient) {
        return medicalRecordRepository.findByPatient(patient);
    }

    public MedicalRecord saveRecord(MedicalRecord record) {
        return medicalRecordRepository.save(record);
    }
}
