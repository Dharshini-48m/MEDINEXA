
package com.medinexa.repository;

import com.medinexa.model.Appointment;
import com.medinexa.model.Patient;
import com.medinexa.model.Doctor;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Patient Appointments
    List<Appointment> findByPatient(Patient patient);

    // Doctor Appointments
    List<Appointment> findByDoctor(Doctor doctor);
}
