package com.medibook.service;

import java.time.LocalDateTime;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.medibook.model.Booking;
import com.medibook.model.Payment;
import com.medibook.repository.BookingRepository;
import com.medibook.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    @Autowired
    public PaymentService(PaymentRepository paymentRepository, BookingRepository bookingRepository) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
    }

    public Payment makePayment(Long bookingId, double amount) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // Mock payment logic: if amount matches test price -> SUCCESS
        String status = (booking.getLabTest().getPrice() == amount) ? "SUCCESS" : "FAILED";

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setAmount(amount);
        payment.setStatus(status);
        payment.setPaymentDate(LocalDateTime.now());

        // If payment success, update booking status
        if ("SUCCESS".equals(status)) {
            booking.setStatus("CONFIRMED");
            bookingRepository.save(booking);
        }

        return paymentRepository.save(payment);
    }

    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }
}
