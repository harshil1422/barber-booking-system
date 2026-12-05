package com.newlook.notification_service.Publisher;

import com.newlook.notification_service.dto.NotificationMessage;
import org.springframework.data.redis.core.StringRedisTemplate;
import tools.jackson.databind.ObjectMapper;

public class NotificationPublisher {

    private static final String CHANNEL =
            "notification-channel";

    private final StringRedisTemplate redisTemplate;
    private final ObjectMapper objectMapper;

    public NotificationPublisher(StringRedisTemplate redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }

    public void publish(NotificationMessage notification) {

        try {
            String json = objectMapper.writeValueAsString(notification);

            redisTemplate.convertAndSend(CHANNEL, json);

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Unable to serialize notification", e);
        }
    }
}
