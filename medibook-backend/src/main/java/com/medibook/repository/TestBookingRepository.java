// src/main/java/com/medibook/repository/TestBookingRepository.java
package com.medibook.repository;

import com.medibook.model.TestBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TestBookingRepository extends JpaRepository<TestBooking, Long> {
    List<TestBooking> findByUser_Id(Long userId); // Correct for user's reports
}
