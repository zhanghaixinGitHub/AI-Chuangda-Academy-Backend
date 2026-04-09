package com.chuangda.learning.service;

import com.chuangda.common.event.DomainEvent;
import com.chuangda.common.event.DomainEventPublisher;
import com.chuangda.learning.service.concurrency.LearningProgressConcurrencyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class LearningProgressService {
    private static final Logger log = LoggerFactory.getLogger(LearningProgressService.class);
    private final LearningProgressConcurrencyService concurrencyService;
    private final DomainEventPublisher domainEventPublisher;

    public LearningProgressService(LearningProgressConcurrencyService concurrencyService, DomainEventPublisher domainEventPublisher) {
        this.concurrencyService = concurrencyService;
        this.domainEventPublisher = domainEventPublisher;
    }

    public LearningProgressConcurrencyService.ProgressState upsertProgress(ProgressUpsertCommand command) {
        log.info("LearningProgressService.upsertProgress >>> userId={}, courseId={}, idempotencyKey={}",
                command.userId(), command.courseId(), command.idempotencyKey());
        LearningProgressConcurrencyService.ProgressState state = concurrencyService.upsert(
                command.userId(), command.courseId(), command.chapterId(), command.progressPercent(), command.learnedSeconds(), command.expectedVersion()
        );
        domainEventPublisher.publish(new DomainEvent(
                "LEARNING_PROGRESS_UPDATED",
                command.userId(),
                command.idempotencyKey(),
                Math.max(1, command.progressPercent() / 10)
        ));
        return state;
    }

    public record ProgressUpsertCommand(
            String userId,
            String courseId,
            String chapterId,
            int progressPercent,
            int learnedSeconds,
            long expectedVersion,
            String idempotencyKey
    ) {}
}
