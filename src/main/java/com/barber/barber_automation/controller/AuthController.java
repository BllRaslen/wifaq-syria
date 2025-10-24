package com.barber.barber_automation.controller;


import com.barber.barber_automation.dto.LoginRequest;
import com.barber.barber_automation.dto.LoginResponse;
import com.barber.barber_automation.entity.User;
import com.barber.barber_automation.repo.UserRepository;
import com.barber.barber_automation.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserRepository userRepository;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {
        var auth = new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword());
        authManager.authenticate(auth); // throws if invalid

        User u = userRepository.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserDetails springUser = org.springframework.security.core.userdetails.User
                .withUsername(u.getEmail())
                .password(u.getPasswordHash())
                .authorities("ROLE_" + u.getRole().getName().toUpperCase())
                .build();

        String token = jwtUtil.generateToken(springUser, Map.of(
                "role", u.getRole().getName(),
                "name", u.getFullName()
        ));

        System.out.println(token);
        return new LoginResponse(token, u.getFullName(), u.getRole().getName());
    }
}
