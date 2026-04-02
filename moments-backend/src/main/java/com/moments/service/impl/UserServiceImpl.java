package com.moments.service.impl;

import com.moments.dto.RegisterRequest;
import com.moments.dto.VerifyOtpRequest;
import com.moments.entity.User;
import com.moments.exception.UserAlreadyExistsException;
import com.moments.repository.UserRepository;
import com.moments.service.EmailService;
import com.moments.service.OtpService;
import com.moments.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    // NEW: Inject encoder
    private final PasswordEncoder passwordEncoder;
    private final OtpService otpService;      // අලුතින් Inject කළා
    private final EmailService emailService;

    @Override
    public void register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already registered");
        }
        //Generate OTP
        String otp = otpService.generateOtp();

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .otpCode(otp)
                .otpExpiry(LocalDateTime.now().plusMinutes(10))
                .enabled(false)
                .build();

        userRepository.save(user);
        emailService.sendOtpEmail(user.getEmail(), otp);
        System.out.println("Saving user: " + user.getEmail() + " " + user.getPassword());
    }

    @Override
    public void verifyUser(VerifyOtpRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getOtpCode() != null && user.getOtpCode().equals(request.getOtp()) &&
                user.getOtpExpiry().isAfter(LocalDateTime.now())) {

            user.setEnabled(true);
            user.setOtpCode(null);
            user.setOtpExpiry(null);
            userRepository.save(user);
        } else {
            throw new RuntimeException("Invalid OTP or code expired");
        }
    }

}
