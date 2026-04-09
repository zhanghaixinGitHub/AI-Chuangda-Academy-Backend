package com.chuangda.report.service;

import com.chuangda.report.controller.AdminDashboardController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AdminReportService {
    private static final Logger log = LoggerFactory.getLogger(AdminReportService.class);

    public AdminDashboardController.AdminDashboardSummary summary(int sampleUserPoints) {
        log.info("AdminReportService.summary >>> 生成后台汇总报表");
        return new AdminDashboardController.AdminDashboardSummary(128, 67, 232.5, 0.78, sampleUserPoints);
    }
}
