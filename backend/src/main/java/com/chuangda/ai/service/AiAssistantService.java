package com.chuangda.ai.service;

import com.chuangda.ai.service.prompt.PromptBuilderFactory;
import com.chuangda.ai.service.knowledge.AiKnowledgeBaseService;
import com.chuangda.ai.service.llm.OpenAiChatService;
import com.chuangda.ai.service.memory.AiSessionMemoryService;
import com.chuangda.ai.service.recommend.AiRecommendationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AiAssistantService {
    private static final Logger log = LoggerFactory.getLogger(AiAssistantService.class);
    private final PromptBuilderFactory promptBuilderFactory;
    private final AiKnowledgeBaseService knowledgeBaseService;
    private final OpenAiChatService openAiChatService;
    private final AiSessionMemoryService sessionMemoryService;
    private final AiRecommendationService recommendationService;

    public AiAssistantService(
            PromptBuilderFactory promptBuilderFactory,
            AiKnowledgeBaseService knowledgeBaseService,
            OpenAiChatService openAiChatService,
            AiSessionMemoryService sessionMemoryService,
            AiRecommendationService recommendationService
    ) {
        this.promptBuilderFactory = promptBuilderFactory;
        this.knowledgeBaseService = knowledgeBaseService;
        this.openAiChatService = openAiChatService;
        this.sessionMemoryService = sessionMemoryService;
        this.recommendationService = recommendationService;
    }

    public AiAnswer ask(String userId, String scene, String question) {
        String prompt = promptBuilderFactory.create(scene).buildPrompt(question);
        log.info("AiAssistantService.ask >>> userId={}, scene={}, promptLength={}", userId, scene, prompt.length());

        AiKnowledgeBaseService.RetrievalResult retrievalResult = knowledgeBaseService.retrieve(question);
        List<AiSessionMemoryService.HistoryItem> history = sessionMemoryService.history(userId);
        String memoryHint = history.isEmpty()
                ? "当前用户首次提问，无历史会话。"
                : "当前用户最近会话条数: " + history.size() + "。请结合上下文连续回答。";
        String llmUserPrompt = """
                %s

                用户问题: %s
                知识库摘要: %s
                参考来源: %s
                %s

                要求:
                1) 仅使用中文回答。
                2) 先给直接结论，再给步骤建议。
                3) 如果知识不足，明确说明并给下一步学习建议。
                """.formatted(prompt, question, retrievalResult.summary(), String.join("、", retrievalResult.sources()), memoryHint);

        String answer = openAiChatService.chat("你是企业学习平台AI助教，请输出准确、简洁、可执行的建议。", llmUserPrompt);
        List<AiRecommendationService.RecommendationItem> recommendations = recommendationService.recommend(userId, question);
        sessionMemoryService.append(userId, scene, question, answer);
        return new AiAnswer(answer, retrievalResult.sources(), recommendations, sessionMemoryService.history(userId).size());
    }

    public List<AiSessionMemoryService.HistoryItem> history(String userId) {
        return sessionMemoryService.history(userId);
    }

    public List<AiRecommendationService.RecommendationItem> recommend(String userId, String focus) {
        return recommendationService.recommend(userId, focus);
    }

    public record AiAnswer(
            String answer,
            List<String> sources,
            List<AiRecommendationService.RecommendationItem> recommendations,
            int historySize
    ) {
    }
}
