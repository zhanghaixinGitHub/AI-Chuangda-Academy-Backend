package com.chuangda.learning.controller;

import com.chuangda.common.web.ApiResponse;
import com.chuangda.common.log.BizTraceLogService;
import com.chuangda.learning.service.LearningProgressService;
import com.chuangda.learning.service.concurrency.LearningProgressConcurrencyService;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/learning")
public class LearningController {
    private static final Logger log = LoggerFactory.getLogger(LearningController.class);
    private final LearningProgressService learningProgressService;
    private final BizTraceLogService bizTraceLogService;

    public LearningController(LearningProgressService learningProgressService, BizTraceLogService bizTraceLogService) {
        this.learningProgressService = learningProgressService;
        this.bizTraceLogService = bizTraceLogService;
    }

    @GetMapping("/tasks")
    public ApiResponse<List<LearningTaskItem>> tasks() {
        log.info("LearningController.tasks >>> 查询学习任务");
        return ApiResponse.ok(List.of(
                new LearningTaskItem("T-1001", "并发编程必修课", "REQUIRED", LocalDateTime.now().plusDays(7).toString(), 35),
                new LearningTaskItem("T-1002", "AI助教使用规范", "OPTIONAL", LocalDateTime.now().plusDays(15).toString(), 10)
        ));
    }

    @PostMapping("/progress")
    public ApiResponse<LearningProgressConcurrencyService.ProgressState> upsert(@RequestBody ProgressUpsertRequest request) {
        log.info("LearningController.upsert >>> taskId={}, courseId={}", request.taskId(), request.courseId());
        bizTraceLogService.trace("LEARNING", "UPSERT_PROGRESS", "taskId=" + request.taskId() + ",courseId=" + request.courseId());
        return ApiResponse.ok(learningProgressService.upsertProgress(new LearningProgressService.ProgressUpsertCommand(
                request.userId() == null ? "U-001" : request.userId(),
                request.courseId(),
                request.chapterId() == null ? "CH-001" : request.chapterId(),
                request.progressPercent(),
                request.learnedSeconds(),
                request.expectedVersion(),
                request.idempotencyKey() == null ? UUID.randomUUID().toString() : request.idempotencyKey()
        )));
    }

    public record LearningTaskItem(String taskId, String taskName, String taskType, String deadline, int progressPercent) {}

    public record ProgressUpsertRequest(
            String userId,
            @NotBlank String taskId,
            @NotBlank String courseId,
            String chapterId,
            @Min(0) @Max(100) int progressPercent,
            @Min(0) int learnedSeconds,
            long expectedVersion,
            String idempotencyKey
    ) {}
}
