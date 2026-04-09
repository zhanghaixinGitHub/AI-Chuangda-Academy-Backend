package com.chuangda.ai.domain;

import java.time.LocalDateTime;

public record AiSession(
        String id,
        String userId,
        String scene,
        String question,
        String answer,
        String sources,
        LocalDateTime createdAt
) {
}
