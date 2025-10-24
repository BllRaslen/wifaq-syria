package com.barber.barber_automation.controller;

import com.barber.barber_automation.dto.UserRegistrationDto;
import com.barber.barber_automation.dto.UserUpdateDto;
import com.barber.barber_automation.entity.User;
import com.barber.barber_automation.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody UserRegistrationDto dto) {
        return userService.registerUser(dto);
    }

    @GetMapping("/verify")
    public String verifyUser(@RequestParam("token") String token) {
        boolean success = userService.verifyAccount(token);
        if (success) {
            return "✅ Account successfully activated! You can log in now.";
        } else {
            return "❌ Invalid activation code or the account is already activated.";
        }
    }

    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestParam String email) {
        userService.sendResetPasswordEmail(email);
        return "📧 A password reset link has been sent to your email.";
    }

    @PostMapping("/update-password")
    public String updatePassword(@RequestParam String token, @RequestParam String newPassword) {
        boolean success = userService.resetPassword(token, newPassword);
        if (success) {
            return "✅ Password successfully updated. You can now log in.";
        } else {
            return "❌ Invalid or expired reset token.";
        }
    }

    @PutMapping("/profile")
    public User updateProfile(@RequestBody UserUpdateDto dto) {
        System.out.println("UserController updateProfile" + dto);
        return userService.updateUserProfile(dto);
    }

    @GetMapping("/profile")
    public User getProfile(@RequestParam(required = false) Long id) {
        return userService.getUserProfile(id);
    }

    @GetMapping("/get/all")
    public Page<User> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        return userService.getAllUsers(page, size, sortBy, sortDir);
    }

    @GetMapping("/stats")
    public Map<String, Object> getUserStatistics() {
        return userService.getUserStatistics();
    }
}
