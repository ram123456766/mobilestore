package com.mobilestore.service;

import com.mobilestore.dto.LoginRequest;
import com.mobilestore.dto.RegisterRequest;

public interface AuthService {

    String register(RegisterRequest request);

    String login(LoginRequest request);
}
