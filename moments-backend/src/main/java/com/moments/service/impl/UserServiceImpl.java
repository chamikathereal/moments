package com.moments.service.impl;

import com.moments.dto.RegisterRequest;
import com.moments.entity.User;
import com.moments.exception.UserAlreadyExistsException;
import com.moments.repository.UserRepository;
import com.moments.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    // NEW: Inject encoder
    private final PasswordEncoder passwordEncoder;

    @Override
    public void register(RegisterRequest request) {

        // NEW: Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException("Email already registered");
        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                // VERY IMPORTANT: hash password before saving
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        userRepository.save(user);
        System.out.println("Saving user: " + user.getEmail() + " " + user.getPassword());
    }
}