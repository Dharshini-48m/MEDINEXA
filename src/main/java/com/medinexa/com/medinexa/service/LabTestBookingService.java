
package com.medinexa.service;

import com.medinexa.model.LabTest;
import com.medinexa.model.LabTestBooking;
import com.medinexa.model.Patient;
import com.medinexa.repository.LabTestBookingRepository;
import com.medinexa.repository.LabTestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class LabTestBookingService {

    private final LabTestBookingRepository bookingRepository;
    private final LabTestRepository labTestRepository;

    public LabTestBookingService(
            LabTestBookingRepository bookingRepository,
            LabTestRepository labTestRepository) {
        this.bookingRepository = bookingRepository;
        this.labTestRepository = labTestRepository;
    }

    @Transactional
    public LabTestBooking bookTest(Long testId, Patient patient, LocalDate appointmentDate) {

        LabTest labTest = labTestRepository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Lab test not found!"));

        if (!labTest.isAvailable()) {
            throw new RuntimeException("This lab test is currently unavailable!");
        }

        if (appointmentDate == null || appointmentDate.isBefore(LocalDate.now())) {
            throw new RuntimeException("Please select a valid appointment date!");
        }

        LabTestBooking booking = new LabTestBooking();
        booking.setPatient(patient);
        booking.setLabTest(labTest);
        booking.setBookingDate(LocalDate.now());
        booking.setAppointmentDate(appointmentDate);
        booking.setStatus("PENDING");

        return bookingRepository.save(booking);
    }

    public List<LabTestBooking> getPatientBookings(Patient patient) {
        return bookingRepository.findByPatient(patient);
    }

    public List<LabTestBooking> getAllBookings() {
        return bookingRepository.findAllByOrderByIdDesc();
    }

    public LabTestBooking updateBookingStatus(Long id, String status) {

        if (!List.of("PENDING", "ACCEPTED", "REJECTED", "COMPLETED")
                .contains(status)) {
            throw new RuntimeException("Invalid booking status!");
        }

        LabTestBooking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found!"));

        booking.setStatus(status);

        return bookingRepository.save(booking);
    }
}
