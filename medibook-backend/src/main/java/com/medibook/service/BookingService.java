package com.medibook.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.medibook.model.Booking;
import com.medibook.model.LabTest;
import com.medibook.model.User;
import com.medibook.repository.BookingRepository;
import com.medibook.repository.LabTestRepository;
import com.medibook.repository.UserRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final LabTestRepository labTestRepository;

    @Autowired
    public BookingService(BookingRepository bookingRepository,
                          UserRepository userRepository,
                          LabTestRepository labTestRepository) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.labTestRepository = labTestRepository;
    }

    // Save booking (used for POST /api/tests/book)
    public Booking save(Booking booking) {
        if (booking.getStatus() == null) {
            booking.setStatus("PENDING");
        }
        if (booking.getBookingDate() == null) {
            booking.setBookingDate(LocalDateTime.now());
        }
        return bookingRepository.save(booking);
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    // Create booking from user and test IDs
    public Booking createBooking(Long userId, Long testId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        LabTest labTest = labTestRepository.findById(testId)
                .orElseThrow(() -> new RuntimeException("Lab Test not found"));

        Booking booking = new Booking();
        booking.setUser(user);
        booking.setLabTest(labTest);
        booking.setBookingDate(LocalDateTime.now());
        booking.setStatus("PENDING");

        return bookingRepository.save(booking);
    }

    // Get bookings for a specific user
    public List<Booking> getUserBookings(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return bookingRepository.findByUser(user);
    }

    // Get booking by ID
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    // Update booking status
    public Booking updateStatus(Long bookingId, String status) {
        return bookingRepository.findById(bookingId)
                .map(existing -> {
                    existing.setStatus(status);
                    return bookingRepository.save(existing);
                })
                .orElse(null);
    }

    // Delete booking
    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
