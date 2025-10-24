package com.barber.barber_automation.dto;

import lombok.Data;

@Data
public class UserRegistrationDto {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String password;
    private String roleName; // ADMIN, STAFF, CUSTOMER

    // حقول خاصة بـ Admin
    private String positionTitle;
    private String officePhone;
    private String notes;

    // حقول خاصة بـ SupportTeam
    private String department;
    private String supportLevel;
    private String expertise;

    // حقول خاصة بـ Staff
    private String jobTitle;
    private double salary;
    private String workDays;
    private String shiftStart; // نص لأن LocalTime يحتاج تحويل
    private String shiftEnd;
    private String bio;

    // حقول خاصة بـ Customer
    private String dateOfBirth; // نص لأن LocalDate يحتاج تحويل
    private String gender;
    private String preferredContactMethod;
}
