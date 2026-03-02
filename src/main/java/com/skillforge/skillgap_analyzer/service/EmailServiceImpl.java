package com.skillforge.skillgap_analyzer.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Value;



@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderEmail;

    @Override
    public void sendOtpEmail(String toEmail, String otp) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderEmail);      // sender = your Gmail
        message.setTo(toEmail);            // ✅ receiver = user email
        message.setSubject("Your OTP - SkillGap Analyzer");
        message.setText("Your OTP is: " + otp + "\nValid for 5 minutes.Do not share this OTP.");

        mailSender.send(message);
    }

    @Override
    public void sendCoinRewardMail(String to, int coins) {

        System.out.println("Sending " + to);

        String subject = "🎉 Congratulations! You Earned Coins";

        String body =
            "Hi,\n\n" +
            "Congratulations! 🎊\n\n" +
            "You earned " + coins + " coins by completing a coding task.\n\n" +
            "Keep learning and growing with SkillGap Analyzer 🚀\n\n" +
            "Regards,\nSkillGap Team";

            sendEmail(to, subject, body);
        }

        private void sendEmail(String to, String subject, String text) {

            try {
                SimpleMailMessage message = new SimpleMailMessage();

                message.setFrom(senderEmail);
                message.setTo(to);
                message.setSubject(subject);
                message.setText(text);

                mailSender.send(message);

                System.out.println("Mail sent");

            } catch (Exception e) {
                System.out.println("Email failed");
                e.printStackTrace();
            }
        }
}

