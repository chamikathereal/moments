package com.moments.service;

public interface EmailService {
    // Send OTP Email
    void sendOtpEmail(String toEmail, String otp);
}
