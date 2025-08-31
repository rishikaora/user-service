package com.example.user.service;

import com.example.user.dto.*;

public interface AuthService {
    String register(RegisterRequest request);
    LoginResponse login(LoginRequest request);
    UserDto getProfile(String email);
}
