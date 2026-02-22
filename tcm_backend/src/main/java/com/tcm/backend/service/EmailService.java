package com.tcm.backend.service;

/**
 * Sends emails (e.g. password reset link).
 */
public interface EmailService {

    void sendPasswordResetEmail(String toEmail, String resetLink);
}
