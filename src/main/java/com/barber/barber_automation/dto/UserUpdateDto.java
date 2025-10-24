package com.barber.barber_automation.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class UserUpdateDto {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String password;
    private String roleName; // ADMIN, STAFF, CUSTOMER
    private String gender;
    private LocalDate dateOfBirth;
    private String city;
    private String country;
    private String address;

    // حقول خاصة بـ Admin
    private String positionTitle;
    private String officePhone;
    private String notes;

    // حقول خاصة بـ SupportTeam
    private String department;
    private String supportLevel;
    private String expertise;

    private String jobTitle;
    private String workDays;
    private String shiftStart;
    private String shiftEnd;
    private boolean available = true;
    private LocalDate hireDate = LocalDate.now();
    private String bio;
    private String preferredContactMethod;
    private String StudentNotes;
}