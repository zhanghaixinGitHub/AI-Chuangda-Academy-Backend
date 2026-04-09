package com.chuangda.ai.service.prompt;

public class SearchPromptBuilder implements PromptBuilder {
    @Override
    public String buildPrompt(String question) {
        return "你是课程检索助手，请返回最匹配的课程关键词与筛选条件。问题：" + question;
    }
}
