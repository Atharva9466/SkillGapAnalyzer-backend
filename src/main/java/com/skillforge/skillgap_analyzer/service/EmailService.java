package com.skillforge.skillgap_analyzer.service;

public interface EmailService {
    void sendOtpEmail(String toEmail, String otp);

    void sendCoinRewardMail(String to, int coins);
} 
