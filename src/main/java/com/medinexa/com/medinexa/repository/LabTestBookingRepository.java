
package com.medinexa.repository;

import com.medinexa.model.LabTestBooking;
import com.medinexa.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LabTestBookingRepository extends JpaRepository<LabTestBooking, Long> {

    List<LabTestBooking> findByPatient(Patient patient);

    List<LabTestBooking> findByStatus(String status);

    List<LabTestBooking> findAllByOrderByIdDesc();
}
