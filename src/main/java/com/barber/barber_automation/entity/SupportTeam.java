package com.barber.barber_automation.entity;

import com.barber.barber_automation.dto.UserRegistrationDto;
import com.barber.barber_automation.dto.UserUpdateDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "support_team")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class SupportTeam extends User {

    private String department; // قسم الدعم (مثل: دعم العملاء، الدعم الفني)
    private String supportLevel; // مستوى الدعم (مثل: المستوى الأول، المستوى الثاني)
    private boolean available = true; // متاح لتقديم الدعم؟
    private String expertise; // التخصص (مثل: استفسارات الحجوزات، مشاكل الدفع)

    @Override
    public String getDisplayInfo() {
        return "Support Team: " + getFullName() + " (" + department + " - " + supportLevel + ")";
    }

    @Override
    public void populateFromDto(UserRegistrationDto dto) {
        this.setDepartment(dto.getDepartment());
        this.setSupportLevel(dto.getSupportLevel());
        this.setExpertise(dto.getExpertise());
    }

    @Override
    public void populateFromDto(UserUpdateDto dto) {
        if (dto.getDepartment() != null && dto.getDepartment().isBlank()) {
            throw new IllegalArgumentException("Department cannot be empty for SupportTeam");
        }
        if (dto.getDepartment() != null) {
            this.setDepartment(dto.getDepartment());
        }
        if (dto.getSupportLevel() != null) {
            this.setSupportLevel(dto.getSupportLevel());
        }
        if (dto.getExpertise() != null) {
            this.setExpertise(dto.getExpertise());
        }
    }
}