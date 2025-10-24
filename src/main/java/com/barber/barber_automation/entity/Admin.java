package com.barber.barber_automation.entity;

import com.barber.barber_automation.dto.UserRegistrationDto;
import com.barber.barber_automation.dto.UserUpdateDto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "admins")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Admin extends User {

    private String positionTitle;    // مثل "Salon Manager" أو "System Admin"
    private String officePhone;
    private String notes;

    @Override
    public String getDisplayInfo() {
        return "Admin: " + getFullName() + " - " + positionTitle;
    }

    @Override
    public void populateFromDto(UserRegistrationDto dto) {
        if (dto.getPositionTitle() == null || dto.getPositionTitle().isBlank()) {
            throw new IllegalArgumentException("Position title is required for Admin");
        }
        this.setPositionTitle(dto.getPositionTitle());
        this.setOfficePhone(dto.getOfficePhone());
        this.setNotes(dto.getNotes());
    }
    @Override
    public void populateFromDto(UserUpdateDto dto) {
        if (dto.getPositionTitle() != null && dto.getPositionTitle().isBlank()) {
            throw new IllegalArgumentException("Position title cannot be empty for Admin");
        }
        if (dto.getPositionTitle() != null) {
            this.setPositionTitle(dto.getPositionTitle());
        }
        if (dto.getOfficePhone() != null) {
            this.setOfficePhone(dto.getOfficePhone());
        }
        if (dto.getNotes() != null) {
            this.setNotes(dto.getNotes());
        }
    }
}


