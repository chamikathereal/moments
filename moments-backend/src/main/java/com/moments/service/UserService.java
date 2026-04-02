package com.moments.service;

import com.moments.dto.RegisterRequest;
import com.moments.dto.VerifyOtpRequest;

public interface UserService {
    void register(RegisterRequest request);

    void verifyUser(VerifyOtpRequest request);
}