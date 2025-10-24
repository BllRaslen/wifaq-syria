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

import java.time.LocalDate;

@Entity
@Table(name = "customers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Customer extends User {

    private int loyaltyPoints = 0;        // نقاط الولاء
    private LocalDate dateOfBirth;
    private String gender;                // Male / Female / Other
    private String preferredContactMethod; // Email / SMS / WhatsApp
    private String notes;                 // ملاحظات داخلية

    @Override
    public String getDisplayInfo() {
        return "Customer: " + getFullName() + " (" + preferredContactMethod + ")";
    }

    public void populateFromDto(UserRegistrationDto dto) {
        this.setDateOfBirth(dto.getDateOfBirth() != null ? LocalDate.parse(dto.getDateOfBirth()) : null);
        this.setGender(dto.getGender());
        this.setPreferredContactMethod(dto.getPreferredContactMethod());
        this.setNotes(dto.getNotes());
    }

    @Override
    public void populateFromDto(UserUpdateDto dto) {
        if (dto.getDateOfBirth() != null) {
            this.setDateOfBirth(LocalDate.parse(dto.getDateOfBirth()));
        }
        if (dto.getGender() != null) {
            this.setGender(dto.getGender());
        }
        if (dto.getPreferredContactMethod() != null) {
            this.setPreferredContactMethod(dto.getPreferredContactMethod());
        }
        if (dto.getNotes() != null) {
            this.setNotes(dto.getNotes());
        }
    }
}
