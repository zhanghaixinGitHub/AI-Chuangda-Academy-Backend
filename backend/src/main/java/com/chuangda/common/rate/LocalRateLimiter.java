package com.chuangda.common.rate;

import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class LocalRateLimiter {
    private final ConcurrentHashMap<String, WindowCounter> counterMap = new ConcurrentHashMap<>();

    public boolean allow(String key, int maxQps) {
        long sec = Instant.now().getEpochSecond();
        WindowCounter counter = counterMap.computeIfAbsent(key, k -> new WindowCounter(sec, new AtomicInteger(0)));
        synchronized (counter) {
            if (counter.epochSecond != sec) {
                counter.epochSecond = sec;
                counter.count.set(0);
            }
            return counter.count.incrementAndGet() <= maxQps;
        }
    }

    private static class WindowCounter {
        long epochSecond;
        AtomicInteger count;

        WindowCounter(long epochSecond, AtomicInteger count) {
            this.epochSecond = epochSecond;
            this.count = count;
        }
    }
}
