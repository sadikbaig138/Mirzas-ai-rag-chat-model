package com.inn.mirzas_ai.dto;

import java.time.Instant;
import java.util.UUID;

public record OtpNotificationDTO(String eventId, UUID userId, String name, String email, String passCode, Instant expireAt,String subject) {

}
