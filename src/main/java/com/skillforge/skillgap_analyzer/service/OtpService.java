package com.skillforge.skillgap_analyzer.service;

public interface OtpService {
    void generateAndSendOtp(String email);
    boolean verifyOtp(String email, String otp);
}
