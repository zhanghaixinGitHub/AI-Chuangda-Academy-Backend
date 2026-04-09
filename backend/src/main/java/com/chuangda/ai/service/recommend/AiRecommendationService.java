package com.chuangda.ai.service.recommend;

import com.chuangda.ai.service.llm.OpenAiChatService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class AiRecommendationService {
    private final OpenAiChatService openAiChatService;
    private final ObjectMapper objectMapper;

    public AiRecommendationService(OpenAiChatService openAiChatService, ObjectMapper objectMapper) {
        this.openAiChatService = openAiChatService;
        this.objectMapper = objectMapper;
    }

    public List<RecommendationItem> recommend(String userId, String focus) {
        String focusText = focus == null ? "" : focus;
        String prompt = """
                你是企业培训课程推荐助手。
                用户ID: %s
                学习关注点: %s

                请返回 JSON 数组，最多 3 条，字段严格为:
                courseId, courseName, reason, score
                score 是 0-1 之间小数。
                不要返回 markdown，不要返回额外解释。
                """.formatted(userId, focusText);
        try {
            String llmText = openAiChatService.chat("你是严谨的JSON输出助手。", prompt);
            List<RecommendationItem> parsed = parseRecommendationJson(llmText);
            if (!parsed.isEmpty()) {
                return parsed;
            }
        } catch (Exception ignored) {
            // 真实AI调用失败时回退到内置推荐，保证接口可用。
        }

        String f = focus == null ? "" : focus.toLowerCase(Locale.ROOT);
        if (f.contains("并发") || f.contains("java")) {
            return List.of(
                    new RecommendationItem("C001", "Java并发编程实战", "基于并发主题匹配推荐", 0.96),
                    new RecommendationItem("C002", "线程池与锁机制深度解析", "基于学习画像推荐", 0.92),
                    new RecommendationItem("C003", "Spring Boot高并发设计", "基于相似用户推荐", 0.89)
            );
        }
        if (f.contains("报销") || f.contains("流程")) {
            return List.of(
                    new RecommendationItem("C101", "企业流程制度解读", "基于流程类关键词推荐", 0.90),
                    new RecommendationItem("C102", "财务与报销制度入门", "基于知识文档关联推荐", 0.87)
            );
        }
        return List.of(
                new RecommendationItem("C900", "新员工通识培训", "默认推荐", 0.80),
                new RecommendationItem("C901", "企业制度速览", "默认推荐", 0.78)
        );
    }

    private List<RecommendationItem> parseRecommendationJson(String llmText) {
        try {
            String cleaned = unwrapJsonArray(llmText);
            JsonNode root = objectMapper.readTree(cleaned);
            if (!root.isArray()) {
                return List.of();
            }
            List<RecommendationItem> items = new ArrayList<>();
            for (JsonNode item : root) {
                String courseId = item.path("courseId").asText("");
                String courseName = item.path("courseName").asText("");
                String reason = item.path("reason").asText("");
                double score = item.path("score").asDouble(0.0);
                if (!courseId.isBlank() && !courseName.isBlank()) {
                    items.add(new RecommendationItem(courseId, courseName, reason, score));
                }
            }
            return items;
        } catch (Exception ex) {
            return List.of();
        }
    }

    private String unwrapJsonArray(String text) {
        if (text == null) {
            return "[]";
        }
        String cleaned = text.trim();
        cleaned = cleaned.replace("```json", "").replace("```", "").trim();
        int start = cleaned.indexOf('[');
        int end = cleaned.lastIndexOf(']');
        if (start >= 0 && end > start) {
            return cleaned.substring(start, end + 1);
        }
        return cleaned;
    }

    public record RecommendationItem(String courseId, String courseName, String reason, double score) {
    }
}
