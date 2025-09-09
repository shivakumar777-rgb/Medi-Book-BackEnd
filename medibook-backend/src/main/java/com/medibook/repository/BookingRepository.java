package com.medibook.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.medibook.model.Booking;
import com.medibook.model.User;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByUser(User user);
}
