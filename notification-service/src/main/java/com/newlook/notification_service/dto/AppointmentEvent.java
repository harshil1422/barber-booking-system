package com.newlook.notification_service.dto;

import java.time.LocalDateTime;

public record AppointmentEvent(
        String appointmentId,
        String barberId,
        String customerName,
        LocalDateTime appointmentTime
) {}