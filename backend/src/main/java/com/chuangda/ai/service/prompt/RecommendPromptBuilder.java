package com.chuangda.ai.service.prompt;

public class RecommendPromptBuilder implements PromptBuilder {
    @Override
    public String buildPrompt(String question) {
        return "你是学习路径规划助手，请按先修关系给出课程推荐。需求：" + question;
    }
}
