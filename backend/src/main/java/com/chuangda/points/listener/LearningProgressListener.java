package com.chuangda.points.listener;

import com.chuangda.common.event.DomainEvent;
import com.chuangda.points.service.PointsLedgerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class LearningProgressListener {
    private static final Logger log = LoggerFactory.getLogger(LearningProgressListener.class);
    private final PointsLedgerService pointsLedgerService;

    public LearningProgressListener(PointsLedgerService pointsLedgerService) {
        this.pointsLedgerService = pointsLedgerService;
    }

    @EventListener
    public void onLearningProgressUpdated(DomainEvent event) {
        log.info("LearningProgressListener.onLearningProgressUpdated >>> type={}, bizId={}", event.type(), event.bizId());
        pointsLedgerService.handleProgressEvent(event);
    }
}
