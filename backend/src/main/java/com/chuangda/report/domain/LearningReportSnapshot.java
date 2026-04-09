package com.chuangda.report.domain;

import java.time.LocalDate;

public record LearningReportSnapshot(
        String id,
        LocalDate reportDate,
        String orgId,
        int learnedUsers,
        double avgLearnHours,
        double passRate,
        double activeRate
) {
}
