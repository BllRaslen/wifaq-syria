package com.barber.barber_automation.dto;

import lombok.Data;

@Data
public class UserUpdateDto {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    private String positionTitle;
    private String officePhone;
    private String notes;

    private String department;
    private String supportLevel;
    private String expertise;

    private String jobTitle;
    private Double salary;
    private String workDays;
    private String shiftStart;
    private String shiftEnd;
    private String bio;

    private String dateOfBirth;
    private String gender;
    private String preferredContactMethod;
}