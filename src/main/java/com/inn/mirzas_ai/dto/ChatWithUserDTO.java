package com.inn.mirzas_ai.dto;

import java.util.UUID;

public record ChatWithUserDTO(String content, UUID userId,Long conversationId) {
}
