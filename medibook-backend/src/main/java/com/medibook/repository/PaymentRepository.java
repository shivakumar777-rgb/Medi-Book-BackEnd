package com.medibook.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.medibook.model.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
