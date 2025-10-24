package com.barber.barber_automation.dto;

import com.barber.barber_automation.entity.Staff;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class SeminarDTO {
    private Long id;
    private String name;
    private String description;
    private LocalDateTime seminarDate;
    private BigDecimal price = BigDecimal.valueOf(0);
    private int durationInMinutes;
    private boolean active = true;
    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    private String meetLink;
    private Staff staff;

}
