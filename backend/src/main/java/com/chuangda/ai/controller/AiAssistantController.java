package com.chuangda.ai.controller;

import com.chuangda.ai.service.AiAssistantService;
import com.chuangda.ai.service.memory.AiSessionMemoryService;
import com.chuangda.ai.service.recommend.AiRecommendationService;
import com.chuangda.common.rate.LocalRateLimiter;
import com.chuangda.common.web.ApiResponse;
import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Validated
@RestController
@RequestMapping({"/api/ai/assistant", "/api/assistant"})
public class AiAssistantController {
    private static final Logger log = LoggerFactory.getLogger(AiAssistantController.class);
    private final AiAssistantService aiAssistantService;
    private final LocalRateLimiter localRateLimiter;

    public AiAssistantController(AiAssistantService aiAssistantService, LocalRateLimiter localRateLimiter) {
        this.aiAssistantService = aiAssistantService;
        this.localRateLimiter = localRateLimiter;
    }

    @PostMapping("/ask")
    public ApiResponse<AiAssistantService.AiAnswer> ask(@RequestBody AskRequest request) {
        if (!localRateLimiter.allow("ai-assistant", 20)) {
            return ApiResponse.fail("请求过于频繁，请稍后重试");
        }
        String userId = request.userId() == null || request.userId().isBlank() ? "U-001" : request.userId();
        log.info("AiAssistantController.ask >>> userId={}, scene={}, question={}", userId, request.scene(), request.question());
        return ApiResponse.ok(aiAssistantService.ask(userId, request.scene(), request.question()));
    }

    @GetMapping("/history")
    public ApiResponse<java.util.List<AiSessionMemoryService.HistoryItem>> history(@RequestParam("userId") String userId) {
        log.info("AiAssistantController.history >>> userId={}", userId);
        return ApiResponse.ok(aiAssistantService.history(userId));
    }

    @GetMapping("/recommendations")
    public ApiResponse<java.util.List<AiRecommendationService.RecommendationItem>> recommendations(
            @RequestParam("userId") String userId,
            @RequestParam(value = "focus", required = false) String focus
    ) {
        log.info("AiAssistantController.recommendations >>> userId={}, focus={}", userId, focus);
        return ApiResponse.ok(aiAssistantService.recommend(userId, focus));
    }

    public record AskRequest(String userId, @NotBlank String question, @NotBlank String scene) {
    }
}
