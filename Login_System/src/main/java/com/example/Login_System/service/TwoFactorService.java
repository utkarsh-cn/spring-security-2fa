package com.example.Login_System.service;

import com.example.Login_System.model.User;

public interface TwoFactorService {

    String generateAndSendCode(User user);

    // Accepts user and entered OTP
    boolean verifyCode(User user, String enteredOtp);
}
