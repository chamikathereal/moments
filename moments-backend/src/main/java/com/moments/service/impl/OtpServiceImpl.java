package com.moments.service.impl;

import com.moments.service.OtpService;
import org.springframework.stereotype.Service;
import java.security.SecureRandom;

@Service
public class OtpServiceImpl implements OtpService {

    private final SecureRandom random = new SecureRandom();

    @Override
    public String generateOtp() {
        // Generate 6 Digit OTP
        int number = random.nextInt(999999);
        return String.format("%06d", number);
    }
}
