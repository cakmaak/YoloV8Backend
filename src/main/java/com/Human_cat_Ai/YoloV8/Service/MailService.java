package com.Human_cat_Ai.YoloV8.Service;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.internet.MimeMessage;

@Service
public class MailService {

    private final JavaMailSender mailSender;

    public MailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendMailWithImage(String text, byte[] imageBytes) throws Exception {

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);

        helper.setTo("yusuf612844@gmail.com");
        helper.setSubject("🚨 AI SECURITY ALERT");

        helper.setText(
            "<h2>Security Alert</h2><p>" + text + "</p><img src='cid:image'>",
            true
        );

        helper.addInline(
            "image",
            new org.springframework.core.io.ByteArrayResource(imageBytes),
            "image/jpeg"
        );

        mailSender.send(message);
    }
}