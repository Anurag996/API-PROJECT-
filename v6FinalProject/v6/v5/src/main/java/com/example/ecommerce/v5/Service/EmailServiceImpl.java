package com.example.ecommerce.v5.Service;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendWelcomeEmail(String to, String name) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(to);
        message.setSubject("Welcome to Ecommerce");

        message.setText("""
                Hello %s,

                Welcome to our Ecommerce Application.

                Your account has been created successfully.

                Thank you for registering.

                Regards,
                Ecommerce Team
                """.formatted(name));

        mailSender.send(message);
    }


}
