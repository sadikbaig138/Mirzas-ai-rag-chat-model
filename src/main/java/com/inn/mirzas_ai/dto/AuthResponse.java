package com.inn.mirzas_ai.dto;

import java.util.UUID;

public record AuthResponse(String message,boolean success,String token, String name, String email, UUID userId) {
}
