package com.barber.barber_automation.dto;

import lombok.Data;

@Data
public class AdminDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String password;
    private String positionTitle;    // مثل "Salon Manager" أو "System Admin"
    private String officePhone;
    private String notes;
}

