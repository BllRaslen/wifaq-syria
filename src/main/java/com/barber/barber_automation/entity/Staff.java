package com.barber.barber_automation.entity;

import com.barber.barber_automation.dto.UserRegistrationDto;
import com.barber.barber_automation.dto.UserUpdateDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "staff")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Staff extends User {

    // 🔹 علاقة مع الصالون
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "salon_id")
    private Salon salon;

    private String jobTitle;          // مصفف شعر - حلاق رجالي - خبيرة تجميل
    private double salary;            // الراتب الشهري
    private String workDays;          // مثلاً: "Mon,Tue,Wed,Fri"
    private LocalTime shiftStart;     // بداية الدوام
    private LocalTime shiftEnd;       // نهاية الدوام
    private boolean available = true; // متاح للحجوزات الآن؟

    private LocalDate hireDate = LocalDate.now();

    private String bio;               // سيرة مختصرة عن الخبرة

    @Override
    public String getDisplayInfo() {
        return "Staff: " + getFullName() + " (" + jobTitle + ")";
    }

    @Override
    public void populateFromDto(UserRegistrationDto dto) {
        this.setJobTitle(dto.getJobTitle());
        this.setSalary(dto.getSalary());
        this.setWorkDays(dto.getWorkDays());
        this.setShiftStart(dto.getShiftStart() != null ? LocalTime.parse(dto.getShiftStart()) : null);
        this.setShiftEnd(dto.getShiftEnd() != null ? LocalTime.parse(dto.getShiftEnd()) : null);
        this.setBio(dto.getBio());
    }

    @Override
    public void populateFromDto(UserUpdateDto dto) {
        if (dto.getJobTitle() != null && dto.getJobTitle().isBlank()) {
            throw new IllegalArgumentException("Job title cannot be empty for Staff");
        }
        if (dto.getJobTitle() != null) {
            this.setJobTitle(dto.getJobTitle());
        }
        if (dto.getSalary() != null) {
            this.setSalary(dto.getSalary());
        }
        if (dto.getWorkDays() != null) {
            this.setWorkDays(dto.getWorkDays());
        }
        if (dto.getShiftStart() != null) {
            this.setShiftStart(LocalTime.parse(dto.getShiftStart()));
        }
        if (dto.getShiftEnd() != null) {
            this.setShiftEnd(LocalTime.parse(dto.getShiftEnd()));
        }
        if (dto.getBio() != null) {
            this.setBio(dto.getBio());
        }
    }

}

