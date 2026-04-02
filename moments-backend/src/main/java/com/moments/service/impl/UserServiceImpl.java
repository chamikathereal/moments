package com.moments.service.impl;

import com.moments.dto.RegisterRequest;
import com.moments.entity.User;
import com.moments.repository.UserRepository;
import com.moments.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void register(RegisterRequest request) {

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .password(request.getPassword()) // hash later
                .build();

        userRepository.save(user);
    }
}