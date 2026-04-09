package com.chuangda.ai.service.prompt;

public class QnaPromptBuilder implements PromptBuilder {
    @Override
    public String buildPrompt(String question) {
        return "你是企业培训助教，只基于企业知识库回答问题，问题：" + question;
    }
}
