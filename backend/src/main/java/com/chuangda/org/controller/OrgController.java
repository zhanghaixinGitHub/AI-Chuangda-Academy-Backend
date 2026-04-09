package com.chuangda.org.controller;

import com.chuangda.common.web.ApiResponse;
import com.chuangda.org.service.OrgManageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/org")
public class OrgController {
    private static final Logger log = LoggerFactory.getLogger(OrgController.class);
    private final OrgManageService orgManageService;

    public OrgController(OrgManageService orgManageService) {
        this.orgManageService = orgManageService;
    }

    @GetMapping("/employees")
    public ApiResponse<java.util.List<EmployeeItem>> employees() {
        log.info("OrgController.employees >>> 查询员工列表");
        return ApiResponse.ok(orgManageService.listEmployees());
    }

    public record EmployeeItem(String id, String name, String account, String orgName, String status) {}
}
