package com.chuangda.learning.service.template;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public abstract class AbstractLearningTaskProcessor {
    private static final Logger log = LoggerFactory.getLogger(AbstractLearningTaskProcessor.class);

    public final void process(String userId, String taskId) {
        log.info("AbstractLearningTaskProcessor.process >>> start userId={}, taskId={}", userId, taskId);
        validate(userId, taskId);
        doProcess(userId, taskId);
        postProcess(userId, taskId);
        log.info("AbstractLearningTaskProcessor.process >>> finish userId={}, taskId={}", userId, taskId);
    }

    protected void validate(String userId, String taskId) {
        // 统一前置校验点，子类按需覆写。
    }

    protected abstract void doProcess(String userId, String taskId);

    protected void postProcess(String userId, String taskId) {
        // 统一后置逻辑，子类按需覆写。
    }
}
