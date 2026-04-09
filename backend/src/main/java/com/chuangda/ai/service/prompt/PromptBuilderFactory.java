package com.chuangda.ai.service.prompt;

import org.springframework.stereotype.Component;

@Component
public class PromptBuilderFactory {
    // 工厂方法模式：根据场景返回不同提示词构建器，后续扩展推荐/检索场景时可直接新增实现。
    public PromptBuilder create(String scene) {
        if ("SEARCH".equalsIgnoreCase(scene)) {
            return new SearchPromptBuilder();
        }
        if ("RECOMMEND".equalsIgnoreCase(scene)) {
            return new RecommendPromptBuilder();
        }
        return new QnaPromptBuilder();
    }
}
