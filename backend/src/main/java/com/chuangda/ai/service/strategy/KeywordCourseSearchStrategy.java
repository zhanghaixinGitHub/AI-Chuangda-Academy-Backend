package com.chuangda.ai.service.strategy;

import com.chuangda.ai.service.llm.OpenAiChatService;
import com.chuangda.ai.service.vo.CourseCard;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class KeywordCourseSearchStrategy implements CourseSearchStrategy {
    private static final Logger log = LoggerFactory.getLogger(KeywordCourseSearchStrategy.class);
    private final OpenAiChatService openAiChatService;
    private final ObjectMapper objectMapper;

    public KeywordCourseSearchStrategy(OpenAiChatService openAiChatService, ObjectMapper objectMapper) {
        this.openAiChatService = openAiChatService;
        this.objectMapper = objectMapper;
    }

    @Override
    public List<CourseCard> search(String query) {
        log.info("KeywordCourseSearchStrategy.search >>> 使用关键词策略检索 query={}", query);
        String prompt = """
                你是企业学习平台课程检索助手。
                用户检索词: %s

                请返回 JSON 数组，最多 5 条，字段严格为:
                courseId, courseName, category, difficulty
                不要返回 markdown，不要返回解释。
                """.formatted(query == null ? "" : query);
        try {
            String llmText = openAiChatService.chat("你是严谨的JSON输出助手。", prompt);
            List<CourseCard> parsed = parseCourseCards(llmText);
            if (!parsed.isEmpty()) {
                return parsed;
            }
        } catch (Exception ex) {
            log.warn("KeywordCourseSearchStrategy.search >>> 真实AI检索失败, reason={}", ex.getMessage());
        }

        return List.of(
                new CourseCard("C001", "Java并发编程实战", "后端", "中级"),
                new CourseCard("C002", "Spring Boot高并发设计", "后端", "高级"),
                new CourseCard("C003", "线程池与锁机制深度解析", "后端", "高级")
        );
    }

    private List<CourseCard> parseCourseCards(String llmText) {
        try {
            String cleaned = unwrapJsonArray(llmText);
            JsonNode root = objectMapper.readTree(cleaned);
            if (!root.isArray()) {
                return List.of();
            }
            List<CourseCard> cards = new ArrayList<>();
            for (JsonNode item : root) {
                String courseId = item.path("courseId").asText("");
                String courseName = item.path("courseName").asText("");
                String category = item.path("category").asText("通用");
                String difficulty = item.path("difficulty").asText("中级");
                if (!courseId.isBlank() && !courseName.isBlank()) {
                    cards.add(new CourseCard(courseId, courseName, category, difficulty));
                }
            }
            return cards;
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
}
