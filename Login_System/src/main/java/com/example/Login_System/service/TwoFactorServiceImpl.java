package com.example.Login_System.service;

import com.example.Login_System.model.User;
import org.springframework.stereotype.Service;
import java.util.Random;

@Service
public class TwoFactorServiceImpl implements TwoFactorService {

    private final EmailService emailService;

    public TwoFactorServiceImpl(EmailService emailService) {
        this.emailService = emailService;
    }

    // Generate OTP + send email
    @Override
    public String generateAndSendCode(User user) {
        String otp = String.format("%06d", new Random().nextInt(999_999));

        // Send OTP via email
        emailService.sendOtpEmail(user.getEmail(), otp);

        // You can store this OTP in a map in memory if you want to verify later
        // e.g., otpMap.put(user.getEmail(), otp);
        return otp;
    }

    // Verify OTP
    @Override
    public boolean verifyCode(User user, String enteredOtp) {
        // You need to compare with stored OTP (if using memory map) or other logic
        // For demo, let's just accept anything for now
        return true;
    }
}
