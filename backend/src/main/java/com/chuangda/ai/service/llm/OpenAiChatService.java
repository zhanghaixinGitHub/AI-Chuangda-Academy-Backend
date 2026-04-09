package com.chuangda.ai.service.llm;

import com.chuangda.ai.config.AiClientConfig;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class OpenAiChatService {
    private static final Logger log = LoggerFactory.getLogger(OpenAiChatService.class);

    private final AiClientConfig aiClientConfig;
    private final ObjectMapper objectMapper;
    private final RestTemplate restTemplate = new RestTemplate();

    public OpenAiChatService(AiClientConfig aiClientConfig, ObjectMapper objectMapper) {
        this.aiClientConfig = aiClientConfig;
        this.objectMapper = objectMapper;
    }

    public String chat(String systemPrompt, String userPrompt) {
        String apiKey = aiClientConfig.getApiKey();
        String baseUrl = aiClientConfig.getBaseUrl();
        String modelName = aiClientConfig.getModelName();
        if (isBlank(apiKey) || isBlank(baseUrl) || isBlank(modelName)) {
            throw new IllegalStateException("AI配置不完整，请检查 app.ai.model-name/base-url/api-key");
        }

        String url = baseUrl.endsWith("/") ? baseUrl + "chat/completions" : baseUrl + "/chat/completions";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        Map<String, Object> payload = Map.of(
                "model", modelName,
                "temperature", 0.2,
                "messages", List.of(
                        Map.of("role", "system", "content", systemPrompt),
                        Map.of("role", "user", "content", userPrompt)
                )
        );

        try {
            ResponseEntity<String> response = restTemplate.postForEntity(url, new HttpEntity<>(payload, headers), String.class);
            String body = response.getBody();
            JsonNode root = objectMapper.readTree(body == null ? "{}" : body);
            String content = root.path("choices").path(0).path("message").path("content").asText("");
            log.info("OpenAiChatService.chat >>> status={}, contentLength={}", response.getStatusCode().value(), content.length());
            return content.trim();
        } catch (Exception ex) {
            log.error("OpenAiChatService.chat >>> 调用失败, reason={}", ex.getMessage(), ex);
            throw new IllegalStateException("调用大模型失败: " + ex.getMessage(), ex);
        }
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
