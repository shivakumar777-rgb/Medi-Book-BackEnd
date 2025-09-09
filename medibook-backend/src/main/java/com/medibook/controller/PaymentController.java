package com.medibook.controller;

import com.medibook.model.Payment;
import com.medibook.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:5173")
public class PaymentController {

    private final PaymentService paymentService;

    @Autowired
    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Make payment
    @PostMapping("/{bookingId}")
    public ResponseEntity<Payment> makePayment(@PathVariable Long bookingId, @RequestParam double amount) {
        Payment payment = paymentService.makePayment(bookingId, amount);
        return ResponseEntity.ok(payment);
    }

    // Get payment details
    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(@PathVariable Long id) {
        return paymentService.getPaymentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
