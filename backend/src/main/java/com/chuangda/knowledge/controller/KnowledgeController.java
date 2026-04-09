package com.chuangda.knowledge.controller;

import com.chuangda.common.web.ApiResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/knowledge")
public class KnowledgeController {
    private static final Logger log = LoggerFactory.getLogger(KnowledgeController.class);

    @GetMapping("/docs")
    public ApiResponse<List<KnowledgeDocItem>> docs(@RequestParam(value = "keyword", required = false) String keyword) {
        log.info("KnowledgeController.docs >>> keyword={}", keyword);
        return ApiResponse.ok(List.of(
                new KnowledgeDocItem("D-001", "企业SOP并发规范", "2026-04-06 22:30:00"),
                new KnowledgeDocItem("D-002", "差旅报销制度说明", "2026-04-06 22:30:00")
        ));
    }

    public record KnowledgeDocItem(String docId, String title, String updatedAt) {}
}
