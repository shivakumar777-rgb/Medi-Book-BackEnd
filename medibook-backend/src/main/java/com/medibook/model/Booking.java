package com.medibook.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bookings")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // User who booked the test
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // The test booked
    @ManyToOne
    @JoinColumn(name = "lab_test_id", nullable = false)
    private LabTest labTest;

    @Column(nullable = false)
    private LocalDateTime bookingDate;

    @Column(nullable = false)
    private String status; // PENDING, CONFIRMED, CANCELLED

    public Booking() {}

    public Booking(User user, LabTest labTest, LocalDateTime bookingDate, String status) {
        this.user = user;
        this.labTest = labTest;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }
    public void setUser(User user) {
        this.user = user;
    }

    public LabTest getLabTest() {
        return labTest;
    }
    public void setLabTest(LabTest labTest) {
        this.labTest = labTest;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }
    public void setBookingDate(LocalDateTime bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
