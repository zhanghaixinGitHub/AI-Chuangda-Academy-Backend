package com.chuangda.ai.service.knowledge;

import com.chuangda.ai.service.llm.OpenAiChatService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class AiKnowledgeBaseService {
    private final OpenAiChatService openAiChatService;

    public AiKnowledgeBaseService(OpenAiChatService openAiChatService) {
        this.openAiChatService = openAiChatService;
    }

    private final List<KnowledgeItem> knowledgeItems = List.of(
            new KnowledgeItem("文档:企业并发编码规范V1", "并发,线程池,锁,乐观锁,幂等", "高并发场景优先使用线程池隔离与幂等机制"),
            new KnowledgeItem("文档:培训任务执行SOP", "培训,任务,学习进度,必修,选修", "培训任务应支持按组织/个人分配，并记录进度"),
            new KnowledgeItem("文档:差旅报销制度说明", "报销,流程,审批,财务", "差旅报销需先提交申请再走审批流程"),
            new KnowledgeItem("课程:Java并发编程实战", "java,并发,锁,线程安全", "课程覆盖线程池、锁优化、并发安全"),
            new KnowledgeItem("课程:Spring Boot高并发设计", "spring,高并发,限流,缓存", "课程覆盖限流、缓存、异步解耦实践")
    );

    public RetrievalResult retrieve(String question) {
        String q = question == null ? "" : question.toLowerCase(Locale.ROOT);
        List<KnowledgeItem> hitItems = new ArrayList<>();
        for (KnowledgeItem item : knowledgeItems) {
            String tags = item.tags().toLowerCase(Locale.ROOT);
            if (q.isBlank() || tags.contains("并发") && q.contains("并发") || tags.contains("培训") && q.contains("培训")
                    || tags.contains("报销") && q.contains("报销") || tags.contains("java") && q.contains("java")
                    || tags.contains("spring") && q.contains("spring")) {
                hitItems.add(item);
            }
        }
        if (hitItems.isEmpty()) {
            hitItems = knowledgeItems.stream().limit(2).toList();
        }
        List<String> sources = hitItems.stream().map(KnowledgeItem::title).toList();
        String fallbackSummary = hitItems.stream().map(KnowledgeItem::summary).limit(2).reduce((a, b) -> a + "；" + b).orElse("暂无知识摘要");
        String summary = buildAiSummary(question, hitItems, fallbackSummary);
        return new RetrievalResult(sources, summary);
    }

    private String buildAiSummary(String question, List<KnowledgeItem> hitItems, String fallbackSummary) {
        String context = hitItems.stream()
                .map(item -> item.title() + "：" + item.summary())
                .reduce((a, b) -> a + "\n" + b)
                .orElse("暂无命中资料");
        String prompt = """
                用户问题: %s
                知识库候选:
                %s

                请输出 80 字以内中文摘要，用于给学习助教回答问题。
                """.formatted(question == null ? "" : question, context);
        try {
            String aiSummary = openAiChatService.chat("你是企业知识库摘要助手。", prompt);
            if (aiSummary != null && !aiSummary.isBlank()) {
                return aiSummary;
            }
        } catch (Exception ignored) {
            // 摘要失败时回退本地摘要，避免影响主流程。
        }
        return fallbackSummary;
    }

    public record KnowledgeItem(String title, String tags, String summary) {
    }

    public record RetrievalResult(List<String> sources, String summary) {
    }
}
