package com.newlook.notification_service.dto;

public record NotificationMessage(
        String notificationId,
        String recipientId,
        String type,
        String message,
        String appointmentId
) {}