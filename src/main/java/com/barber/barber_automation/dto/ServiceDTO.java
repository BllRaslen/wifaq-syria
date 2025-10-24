package com.barber.barber_automation.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class ServiceDTO {
    private String name;

    private String description;
    private BigDecimal price;
    private int durationInMinutes;

    private boolean active = true;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    private SalonDTO salon;

}
