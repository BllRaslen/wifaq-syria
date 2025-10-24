package com.barber.barber_automation.dto;

import lombok.Data;

@Data
public class LoginResponse {
    private String token;
    private String fullName;
    private String role;
    public LoginResponse(String token, String fullName, String role) {
        this.token = token;
        this.fullName = fullName;
        this.role = role;
    }
}
