package com.example.hybridimageencryption.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final Optional<JavaMailSender> mailSender;

    @Value("${spring.mail.from:no-reply@hybridimageencryption.local}")
    private String fromAddress;

    public EmailService(Optional<JavaMailSender> mailSender) {
        this.mailSender = mailSender;
    }

    public boolean sendAccessKeyEmail(String recipientEmail,
                                     String recipientName,
                                     String imageName,
                                     String accessKey) {
        if (recipientEmail == null || recipientEmail.trim().isEmpty()) {
            log.warn("Cannot send access key email: recipient email is missing.");
            return false;
        }
        if (!mailSender.isPresent()) {
            log.error("Cannot send access key email: SMTP is not configured.");
            return false;
        }
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromAddress);
            message.setTo(recipientEmail.trim());
            message.setSubject("Your Image Access Request Has Been Approved");
            message.setText(buildBody(recipientName, imageName, accessKey));
            mailSender.get().send(message);
            log.info("Access key email sent successfully.");
            return true;
        } catch (Exception e) {
            log.error("Failed to send access key email: {}", e.getMessage());
            return false;
        }
    }

    private String buildBody(String recipientName, String imageName, String accessKey) {
        if (recipientName == null || recipientName.trim().isEmpty()) {
            recipientName = "User";
        }
        if (imageName == null) {
            imageName = "requested image";
        }
        return "Hello " + recipientName + ",\n\n"
                + "Your request to access the image \"" + imageName + "\" has been approved by the image owner.\n\n"
                + "Your access key is:\n\n"
                + accessKey + "\n\n"
                + "Please use this key on the application's existing access-key validation page to continue "
                + "with the authorized image download process.\n\n"
                + "Keep this key confidential and do not share it with other users.\n\n"
                + "Thank you.\n\n"
                + "HybridImageEncryption Team";
    }
}