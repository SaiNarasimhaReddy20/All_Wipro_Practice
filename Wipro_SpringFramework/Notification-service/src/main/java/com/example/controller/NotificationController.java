package com.example.controller;



import com.example.service.NotificationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@Tag(name = "Notification Service", description = "APIs for sending notifications")
public class NotificationController {
    
    @Autowired
    private NotificationService notificationService;
    
    @PostMapping("/app-downloaded")
    @Operation(summary = "Send app downloaded notification")
    public void sendAppDownloadedNotification(
            @RequestParam Long appId,
            @RequestParam String recipientEmail) {
        notificationService.sendAppDownloadedNotification(appId, recipientEmail);
    }
    
    @PostMapping("/app-updated")
    @Operation(summary = "Send app updated notification")
    public void sendAppUpdatedNotification(
            @RequestParam Long appId,
            @RequestParam String version,
            @RequestParam String recipientEmail) {
        notificationService.sendAppUpdatedNotification(appId, version, recipientEmail);
    }
    
    @PostMapping("/user-notification")
    @Operation(summary = "Send user notification")
    public void sendUserNotification(
            @RequestParam String userId,
            @RequestParam String message,
            @RequestParam String recipientEmail) {
        notificationService.sendUserNotification(userId, message, recipientEmail);
    }
    
    @PostMapping("/send-email")
    @Operation(summary = "Send generic email")
    public void sendEmail(
            @RequestParam String to,
            @RequestParam String subject,
            @RequestParam String text) {
        notificationService.sendEmail(to, subject, text);
    }
}