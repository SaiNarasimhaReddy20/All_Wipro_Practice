package com.example.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    
    @Autowired
    private JavaMailSender mailSender;
    
    public void sendAppDownloadedNotification(Long appId, String recipientEmail) {
        String subject = "App Downloaded Notification";
        String message = String.format("Your app with ID %d has been downloaded by a user.", appId);
        
        sendEmail(recipientEmail, subject, message);
    }
    
    public void sendAppUpdatedNotification(Long appId, String version, String recipientEmail) {
        String subject = "App Updated Notification";
        String message = String.format("Your app with ID %d has been updated to version %s.", appId, version);
        
        sendEmail(recipientEmail, subject, message);
    }
    
    public void sendUserNotification(String userId, String messageContent, String recipientEmail) {
        String subject = "User Notification";
        String message = String.format("Notification for user %s: %s", userId, messageContent);
        
        sendEmail(recipientEmail, subject, message);
    }
    
    public void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        message.setFrom("noreply@playstore.com");
        
        try {
            mailSender.send(message);
            System.out.println("Email sent successfully to: " + to);
        } catch (Exception e) {
            System.err.println("Failed to send email to: " + to + ", Error: " + e.getMessage());
        }
    }
}