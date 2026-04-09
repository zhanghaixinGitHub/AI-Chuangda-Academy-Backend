package com.chuangda.ai.service.memory;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class AiSessionMemoryService {
    private final ConcurrentHashMap<String, List<HistoryItem>> historyMap = new ConcurrentHashMap<>();

    public void append(String userId, String scene, String question, String answer) {
        // 使用并发安全容器保存会话记忆，确保高并发下不会丢历史。
        historyMap.computeIfAbsent(userId, k -> new ArrayList<>())
                .add(new HistoryItem(scene, question, answer, LocalDateTime.now().toString()));
        // 控制记忆窗口，避免会话无限增长造成内存膨胀。
        List<HistoryItem> items = historyMap.get(userId);
        if (items.size() > 20) {
            historyMap.put(userId, new ArrayList<>(items.subList(items.size() - 20, items.size())));
        }
    }

    public List<HistoryItem> history(String userId) {
        return historyMap.getOrDefault(userId, List.of());
    }

    public record HistoryItem(String scene, String question, String answer, String createdAt) {
    }
}
