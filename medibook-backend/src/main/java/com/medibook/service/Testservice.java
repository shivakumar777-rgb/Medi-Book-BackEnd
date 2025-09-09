package com.medibook.service;

import com.medibook.model.TestBooking;
import com.medibook.repository.TestBookingRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class Testservice {

    private final TestBookingRepository bookingRepository;

    @Autowired
    public Testservice(TestBookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    // Save a new test booking
    public TestBooking bookTest(TestBooking booking) {
        return bookingRepository.save(booking);
    }

    // Retrieve all test bookings
    public List<TestBooking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Retrieve a test booking by ID
    public TestBooking getBookingById(Long id) {
        Optional<TestBooking> booking = bookingRepository.findById(id);
        return booking.orElse(null);
    }

    // Update an existing test booking
    public TestBooking updateBooking(Long id, TestBooking updatedBooking) {
        return bookingRepository.findById(id)
                .map(existing -> {
                    existing.setPatientName(updatedBooking.getPatientName());
                    existing.setAge(updatedBooking.getAge());
                    existing.setGender(updatedBooking.getGender());
                    existing.setBloodGroup(updatedBooking.getBloodGroup());
                    existing.setTestName(updatedBooking.getTestName());
                    existing.setBookingDate(updatedBooking.getBookingDate());
                    existing.setUser(updatedBooking.getUser());
                    // Add other fields to update as needed
                    return bookingRepository.save(existing);
                })
                .orElse(null);
    }

    // Delete a test booking by ID
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
