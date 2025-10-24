package com.barber.barber_automation.entity;

import com.barber.barber_automation.dto.UserRegistrationDto;
import com.barber.barber_automation.dto.UserUpdateDto;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public abstract class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    private String gender;
    private LocalDate dateOfBirth;

    @Column(length = 512)
    private String verificationToken;

    @Column(unique = true, nullable = false)
    private String email;

    private String phone;

    @Column(nullable = false)
    private String passwordHash;

    private boolean enabled = true;

    private String address;
    private String city;
    private String country;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id")
    private Role role;

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public abstract String getDisplayInfo();
    public abstract void populateFromDto(UserRegistrationDto dto);

    public abstract void populateFromDto(UserUpdateDto dto);
}

