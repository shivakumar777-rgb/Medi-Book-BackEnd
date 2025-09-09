// src/main/java/com/medibook/model/TestBooking.java
package com.medibook.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "test_bookings")
public class TestBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String patientName;
    private int age;
    private String gender;
    private String bloodGroup;
    private String testName;
    private LocalDate bookingDate;

    // Many bookings can belong to one user
    @ManyToOne
    @JoinColumn(name = "user_id") // foreign key column
    private User user;

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getBloodGroup() { return bloodGroup; }
    public void setBloodGroup(String bloodGroup) { this.bloodGroup = bloodGroup; }

    public String getTestName() { return testName; }
    public void setTestName(String testName) { this.testName = testName; }

    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}
