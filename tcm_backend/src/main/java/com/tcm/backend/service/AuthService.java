package com.tcm.backend.service;

import com.tcm.backend.dto.AuthResponse;
import com.tcm.backend.dto.ForgotPasswordRequest;
import com.tcm.backend.dto.LoginRequest;
import com.tcm.backend.dto.RegisterRequest;
import com.tcm.backend.dto.ResetPasswordRequest;

public interface AuthService {

    AuthResponse login(LoginRequest request);

    AuthResponse register(RegisterRequest request);

    void forgotPassword(ForgotPasswordRequest request);

    void resetPassword(ResetPasswordRequest request);
}
