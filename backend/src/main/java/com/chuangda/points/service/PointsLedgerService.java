package com.chuangda.points.service;

import com.chuangda.common.event.DomainEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class PointsLedgerService {
    private static final Logger log = LoggerFactory.getLogger(PointsLedgerService.class);
    private final Set<String> idempotencySet = ConcurrentHashMap.newKeySet();
    private final ConcurrentHashMap<String, AtomicInteger> pointsAccount = new ConcurrentHashMap<>();

    @Async("bizAsyncExecutor")
    public void handleProgressEvent(DomainEvent event) {
        if (!"LEARNING_PROGRESS_UPDATED".equals(event.type())) {
            return;
        }
        // 幂等键策略：同一业务事件仅允许一次积分入账，避免并发重复记账。
        String key = event.type() + ":" + event.bizId();
        if (!idempotencySet.add(key)) {
            log.info("PointsLedgerService.handleProgressEvent >>> 重复事件已忽略 key={}", key);
            return;
        }
        pointsAccount.computeIfAbsent(event.userId(), u -> new AtomicInteger(0)).addAndGet(event.value());
        log.info("PointsLedgerService.handleProgressEvent >>> userId={}, add={}, time={}",
                event.userId(), event.value(), LocalDateTime.now());
    }

    public int queryBalance(String userId) {
        return pointsAccount.getOrDefault(userId, new AtomicInteger(0)).get();
    }
}
