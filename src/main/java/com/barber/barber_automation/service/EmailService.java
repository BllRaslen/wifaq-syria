package com.barber.barber_automation.service;

import com.barber.barber_automation.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    @Value("${app.base.url}")
    private String appBaseUrl;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }

    public void sendVerificationEmail(User user, String verificationToken) {
        String verifyLink = appBaseUrl + "/api/users/verify?token=" + verificationToken;
        String subject = "Activate your account in Barber Automation";
        String message = """
        Hello %s,
        
        Thank you for registering in the Barber Automation system.
        To activate your account, click on the following link:
        
        %s
        
        If you did not register, please ignore this message.
        """.formatted(user.getFullName(), verifyLink);

        sendEmail(user.getEmail(), subject, message);
    }

    public void sendResetPasswordEmail(User user, String verificationToken) {
        String resetLink = appBaseUrl + "/api/users/reset-password?token=" + verificationToken;
        String subject = "Password Reset - Barber Automation";
        String body = """
        Hello %s,
        
        You have requested a password reset.
        Click the following link to reset your password (valid for 30 minutes):
        
        %s
        
        If you did not request this action, please ignore this message.
        """.formatted(user.getFullName(), resetLink);

        sendEmail(user.getEmail(), subject, body);
    }
}
