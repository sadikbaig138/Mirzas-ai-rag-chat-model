package com.inn.mirzas_ai.dto;

import java.util.UUID;

public record AuthResponse(String message,String token, String name, String email, UUID userId) {
}
