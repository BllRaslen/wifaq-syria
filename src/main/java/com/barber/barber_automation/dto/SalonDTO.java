package com.barber.barber_automation.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class SalonDTO {
    private Long id;
    private String name;
    private String address;
    private String city;
    private String phone;
    private String email;
    private String description;
    private boolean active = true;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    private AdminDTO owner;

}
