// src/main/java/com/medibook/service/ReportService.java
package com.medibook.service;

import com.medibook.model.TestBooking;
import com.medibook.repository.TestBookingRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReportService {

    private final TestBookingRepository bookingRepository;

    public ReportService(TestBookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<TestBooking> getReportsByUserId(Long userId) {
        return bookingRepository.findByUser_Id(userId);
    }
}
