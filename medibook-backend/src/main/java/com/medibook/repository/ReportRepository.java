package com.medibook.repository;

import com.medibook.model.TestBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReportRepository extends JpaRepository<TestBooking, Long> {

    List<TestBooking> findByUserId(Long userId);  // Only fetch bookings for this user

}
