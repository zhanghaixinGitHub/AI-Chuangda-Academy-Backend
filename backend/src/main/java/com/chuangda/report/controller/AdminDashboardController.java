package com.chuangda.report.controller;

import com.chuangda.common.web.ApiResponse;
import com.chuangda.points.service.PointsLedgerService;
import com.chuangda.report.service.AdminReportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/dashboard")
public class AdminDashboardController {
    private static final Logger log = LoggerFactory.getLogger(AdminDashboardController.class);
    private final PointsLedgerService pointsLedgerService;
    private final AdminReportService adminReportService;

    public AdminDashboardController(PointsLedgerService pointsLedgerService, AdminReportService adminReportService) {
        this.pointsLedgerService = pointsLedgerService;
        this.adminReportService = adminReportService;
    }

    @GetMapping("/summary")
    public ApiResponse<AdminDashboardSummary> summary() {
        log.info("AdminDashboardController.summary >>> 查询后台汇总指标");
        return ApiResponse.ok(adminReportService.summary(pointsLedgerService.queryBalance("U-001")));
    }

    public record AdminDashboardSummary(
            int userCount,
            int activeUserCount,
            double learnedHours,
            double completionRate,
            int sampleUserPoints
    ) {}
}
