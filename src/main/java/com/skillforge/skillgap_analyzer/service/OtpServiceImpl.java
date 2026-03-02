package com.skillforge.skillgap_analyzer.service;

import com.skillforge.skillgap_analyzer.entity.OtpCode;
import com.skillforge.skillgap_analyzer.repository.OtpRepository;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.Optional;

@Service
public class OtpServiceImpl implements OtpService {

    private final OtpRepository otpRepository;
    private final EmailService emailService;

    public OtpServiceImpl(OtpRepository otpRepository,
                          EmailService emailService) {
        this.otpRepository = otpRepository;
        this.emailService = emailService;
    }

    @Transactional
    public void generateAndSendOtp(String email) {
        String otp = String.valueOf(100000 + new Random().nextInt(900000));

        OtpCode code = new OtpCode();

        email = email.trim().toLowerCase();
        code.setUserEmail(email);
        code.setOtp(otp);
        code.setExpiresAt(LocalDateTime.now().plusMinutes(5));
        code.setUsed(false);

        otpRepository.save(code);

        System.out.println("Debug: otp saved = " + otp + " for "+ email);
        emailService.sendOtpEmail(email, otp);
    }

    @Override
    public boolean verifyOtp(String email, String otp) {

        System.out.println("DEBUG: RAW EMAIL = [" + email + "]");
        System.out.println("DEBUG: RAW OTP   = [" + otp + "]");

        email = email.trim().toLowerCase();
        otp = otp.trim();

        System.out.println("DEBUG: CLEAN EMAIL = [" + email + "]");


    Optional<OtpCode> optionalOtp =
            otpRepository.findTopByUserEmailAndUsedFalseOrderByExpiresAtDesc(email);

    if (optionalOtp.isEmpty()) {
        System.out.println("Debug: No Otp found for" + email);
        return false; // Invalid OTP
    }

    OtpCode otpCode = optionalOtp.get();

    System.out.println("DEBUG: DB OTP = " + otpCode.getOtp());
    System.out.println("DEBUG: USER OTP = " + otp);

    // OTP match check
    if (!otpCode.getOtp().trim().equals(otp.trim())) {
        System.out.println("DEBUG: OTP mismatch");
        return false;
    }

    // Expiry check (CORRECT)
    if (otpCode.getExpiresAt().isBefore(LocalDateTime.now())) {
        System.out.println("Debug: OTP expired");
        return false; // Expired OTP
    }

    // Mark as used
    otpCode.setUsed(true);
    otpRepository.save(otpCode);

    System.out.println("Debug: OTP verified successfully");

    return true; // Success
}

}
