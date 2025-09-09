package com.medibook.controller;

import com.medibook.model.TestBooking;
import com.medibook.repository.TestBookingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TestController {

    private final TestBookingRepository testBookingRepository;

    @Autowired
    public TestController(TestBookingRepository testBookingRepository) {
        this.testBookingRepository = testBookingRepository;
    }

    // Retrieve all bookings
    public List<TestBooking> getAllBookings() {
        return testBookingRepository.findAll();
    }

    // Retrieve booking by Id
    public TestBooking getBookingById(Long id) {
        Optional<TestBooking> booking = testBookingRepository.findById(id);
        return booking.orElse(null);
    }

    // Save new booking
    public TestBooking bookTest(TestBooking booking) {
        return testBookingRepository.save(booking);
    }

    // Update existing booking
    public TestBooking updateBooking(Long id, TestBooking updatedBooking) {
        return testBookingRepository.findById(id)
                .map(existing -> {
                    existing.setPatientName(updatedBooking.getPatientName());
                    existing.setAge(updatedBooking.getAge());
                    existing.setGender(updatedBooking.getGender());
                    existing.setBloodGroup(updatedBooking.getBloodGroup());
                    existing.setTestName(updatedBooking.getTestName());
                    existing.setBookingDate(updatedBooking.getBookingDate());
                    existing.setUser(updatedBooking.getUser());
                    // Update other fields as needed
                    return testBookingRepository.save(existing);
                })
                .orElse(null);
    }

    // Delete booking by Id
    public void deleteBooking(Long id) {
        testBookingRepository.deleteById(id);
    }
}
