package com.barber.barber_automation.dto;

import com.barber.barber_automation.entity.Seminar;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class UserRegistrationDto {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String password;
    private String roleName; // ADMIN, STAFF, CUSTOMER
    private String gender;
    private LocalDate dateOfBirth;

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
    private List<Seminar> seminars = new ArrayList<>();

    // حقول خاصة بـ Student
    private String preferredContactMethod;
    private String StudentNotes;

}
