package com.tcm.backend.serviceImpl;

import com.tcm.backend.dto.AuthResponse;
import com.tcm.backend.dto.ForgotPasswordRequest;
import com.tcm.backend.dto.LoginRequest;
import com.tcm.backend.dto.RegisterRequest;
import com.tcm.backend.dto.ResetPasswordRequest;
import com.tcm.backend.entity.PasswordResetToken;
import com.tcm.backend.entity.Role;
import com.tcm.backend.entity.User;
import com.tcm.backend.exception.BadRequestException;
import com.tcm.backend.repository.PasswordResetTokenRepository;
import com.tcm.backend.repository.UserRepository;
import com.tcm.backend.service.AuthService;
import com.tcm.backend.service.EmailService;
import com.tcm.backend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final int RESET_TOKEN_VALID_HOURS = 1;

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;
    private final EmailService emailService;

    @Value("${app.frontend-url:http://localhost:5173}")
    private String frontendUrl;

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
        String token = jwtUtil.generateToken(authentication);
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new BadRequestException("User not found"));
        return buildAuthResponse(token, user);
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new BadRequestException("Username already taken");
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BadRequestException("Email already registered");
        }
        Role role = Role.TESTER;
        if (request.getRole() != null && request.getRole().equalsIgnoreCase("ADMIN")) {
            role = Role.ADMIN;
        }
        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .role(role)
                .build();
        user = userRepository.save(user);
        String token = jwtUtil.generateToken(user.getUsername());
        return buildAuthResponse(token, user);
    }

    @Override
    @Transactional
    public void forgotPassword(ForgotPasswordRequest request) {
        User user = userRepository.findByEmail(request.getEmail()).orElse(null);
        if (user == null) {
            // Do not reveal whether email exists; always return success with same message
            return;
        }
        tokenRepository.deleteByUserId(user.getId());
        String tokenValue = UUID.randomUUID().toString();
        Instant expiresAt = Instant.now().plusSeconds(RESET_TOKEN_VALID_HOURS * 3600L);
        PasswordResetToken token = PasswordResetToken.builder()
                .token(tokenValue)
                .userId(user.getId())
                .expiresAt(expiresAt)
                .build();
        tokenRepository.save(token);
        String resetLink = frontendUrl + "/reset-password?token=" + tokenValue;
        emailService.sendPasswordResetEmail(user.getEmail(), resetLink);
    }

    @Override
    @Transactional
    public void resetPassword(ResetPasswordRequest request) {
        PasswordResetToken tokenEntity = tokenRepository.findByToken(request.getToken())
                .orElseThrow(() -> new BadRequestException("Invalid or expired reset link"));
        if (tokenEntity.getExpiresAt().isBefore(Instant.now())) {
            tokenRepository.delete(tokenEntity);
            throw new BadRequestException("Reset link has expired. Please request a new one.");
        }
        User user = userRepository.findById(tokenEntity.getUserId())
                .orElseThrow(() -> new BadRequestException("User not found"));
        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
        tokenRepository.delete(tokenEntity);
    }

    private AuthResponse buildAuthResponse(String token, User user) {
        return AuthResponse.builder()
                .token(token)
                .type("Bearer")
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole().name())
                .build();
    }
}
