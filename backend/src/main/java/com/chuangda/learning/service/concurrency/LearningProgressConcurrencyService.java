package com.chuangda.learning.service.concurrency;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

@Service
public class LearningProgressConcurrencyService {
    private static final Logger log = LoggerFactory.getLogger(LearningProgressConcurrencyService.class);
    private final ConcurrentHashMap<String, ProgressState> progressStore = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, ReentrantLock> lockMap = new ConcurrentHashMap<>();

    public ProgressState upsert(String userId, String courseId, String chapterId, int progressPercent, int learnedSeconds, long expectedVersion) {
        String key = userId + ":" + courseId + ":" + chapterId;
        ReentrantLock lock = lockMap.computeIfAbsent(key, k -> new ReentrantLock());
        lock.lock();
        try {
            ProgressState oldState = progressStore.getOrDefault(key, new ProgressState(key, 0, 0, 0));
            if (oldState.version() != expectedVersion) {
                throw new IllegalStateException("版本冲突，请刷新后重试");
            }
            ProgressState newState = new ProgressState(key, progressPercent, learnedSeconds, oldState.version() + 1);
            progressStore.put(key, newState);
            log.info("LearningProgressConcurrencyService.upsert >>> key={}, progress={}, version={}",
                    key, progressPercent, newState.version());
            return newState;
        } finally {
            lock.unlock();
        }
    }

    public record ProgressState(String key, int progressPercent, int learnedSeconds, long version) {}
}
