package com.skillforge.skillgap_analyzer.controller;

import com.skillforge.skillgap_analyzer.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestMailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/test-mail")
    public String sendTestMail() {
        emailService.sendOtpEmail("yourgmail@gmail.com", "123456");
        return "OTP email sent successfully";
    }
}
