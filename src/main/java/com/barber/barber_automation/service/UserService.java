package com.barber.barber_automation.service;

import com.barber.barber_automation.dto.UserRegistrationDto;
import com.barber.barber_automation.dto.UserUpdateDto;
import com.barber.barber_automation.entity.*;
import com.barber.barber_automation.repo.RoleRepository;
import com.barber.barber_automation.repo.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;


    public User registerUser(UserRegistrationDto dto) {
        User user = switch (dto.getRoleName().toUpperCase()) {
            case "ADMIN" -> new Admin();
            case "STAFF" -> new Staff();
            case "SUPPORT_TEAM" -> new SupportTeam();
            default -> new Student();
        };

        Role role = roleRepository.findByName(dto.getRoleName().toUpperCase())
                .orElseThrow(() -> new RuntimeException("Role not found: " + dto.getRoleName()));
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
        user.setGender(dto.getGender());
        user.setDateOfBirth(dto.getDateOfBirth());
        user.setRole(role);

        user.populateFromDto(dto);

        String token = UUID.randomUUID().toString();
        user.setVerificationToken(token);
        user.setEnabled(false);
        User saved = userRepository.save(user);

        emailService.sendVerificationEmail(saved, token);

        return saved;
    }

    public boolean verifyAccount(String token) {
        User user = userRepository.findAll().stream()
                .filter(u -> token.equals(u.getVerificationToken()))
                .findFirst()
                .orElse(null);

        if (user == null) return false;

        user.setEnabled(true);
        user.setVerificationToken(null);
        userRepository.save(user);
        return true;
    }

    public void sendResetPasswordEmail(String email) {
        Optional<User> userOpt = userRepository.findByEmail(email);
        if (userOpt.isEmpty())
            throw new RuntimeException("User not found with email: " + email);

        User user = userOpt.get();

        String token = UUID.randomUUID().toString();
        user.setVerificationToken(token);
        User saved = userRepository.save(user);

        emailService.sendResetPasswordEmail(saved, token);

    }

    public boolean resetPassword(String token, String newPassword) {
        Optional<User> userOpt = userRepository.findByVerificationToken(token);
        if (userOpt.isEmpty()) return false;

        User user = userOpt.get();

        user.setPasswordHash(passwordEncoder.encode(newPassword));
        user.setVerificationToken(null);
        userRepository.save(user);
        return true;
    }

    public User updateUserProfile(UserUpdateDto dto) {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = userDetails.getUsername();

        System.out.println("User Details: " + userDetails.getUsername());

        System.out.println("Email: " + email);


        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found: " + email));

        if (dto.getFirstName() != null) {
            user.setFirstName(dto.getFirstName());
        }
        if (dto.getLastName() != null) {
            user.setLastName(dto.getLastName());
        }
        if (dto.getGender() != null) {
            user.setGender(dto.getGender());
        }
        if (dto.getDateOfBirth() != null) {
            user.setDateOfBirth(dto.getDateOfBirth());
        }
        if (dto.getCity() != null) {
            user.setCity(dto.getCity());
        }
        if (dto.getCountry() != null) {
            user.setCountry(dto.getCountry());
        }
        if (dto.getAddress() != null) {
            user.setAddress(dto.getAddress());
        }
        if (dto.getEmail() != null) {
            if (!dto.getEmail().equals(email)) {
                user.setEmail(dto.getEmail());
                String token = UUID.randomUUID().toString();
                user.setVerificationToken(token);
                user.setEnabled(false);
                emailService.sendVerificationEmail(user, token);
            }
        }
        if (dto.getPhone() != null) {
            user.setPhone(dto.getPhone());
        }

        user.populateFromDto(dto);

        user.setUpdatedAt(LocalDateTime.now());

        return userRepository.save(user);
    }

    public User getUserProfile(Long id) {
        if (id != null) {
            return userRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        }

        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email;

        if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername();
        } else {
            email = principal.toString();
        }

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found: " + email));
    }

    public Page<User> getAllUsers(int page, int size, String sortBy, String sortDir) {
        Sort sort = sortDir.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return userRepository.findAll(pageable);
    }

    public Map<String, Object> getUserStatistics() {
        List<User> allUsers = userRepository.findAll();
        Map<String, Object> stats = new HashMap<>();

        long totalUsers = allUsers.size();
        long totalAdmins = allUsers.stream().filter(u -> u.getRole().getName().equalsIgnoreCase("ADMIN")).count();
        long totalStaff = allUsers.stream().filter(u -> u.getRole().getName().equalsIgnoreCase("STAFF")).count();
        long totalCustomers = allUsers.stream().filter(u -> u.getRole().getName().equalsIgnoreCase("CUSTOMER")).count();
        long totalSupport = allUsers.stream().filter(u -> u.getRole().getName().equalsIgnoreCase("SUPPORT_TEAM")).count();
        long enabledUsers = allUsers.stream().filter(User::isEnabled).count();
        long disabledUsers = totalUsers - enabledUsers;

        stats.put("totalUsers", totalUsers);
        stats.put("enabledUsers", enabledUsers);
        stats.put("disabledUsers", disabledUsers);
        stats.put("admins", totalAdmins);
        stats.put("staff", totalStaff);
        stats.put("students", totalCustomers);
        stats.put("supportTeam", totalSupport);

        return stats;
    }

}
