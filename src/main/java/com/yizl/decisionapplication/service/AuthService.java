package com.yizl.decisionapplication.service;

import com.yizl.decisionapplication.dto.LoginRequest;
import com.yizl.decisionapplication.dto.LoginResponse;
import com.yizl.decisionapplication.dto.RegisterRequest;

public interface AuthService {
    boolean register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    LoginResponse refresh(String username, String role);

    void logout(String username);

}
