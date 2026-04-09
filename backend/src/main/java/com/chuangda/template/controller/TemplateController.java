package com.chuangda.template.controller;

import com.chuangda.common.web.ApiResponse;
import com.chuangda.template.service.TemplateManageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/template")
public class TemplateController {
    private static final Logger log = LoggerFactory.getLogger(TemplateController.class);
    private final TemplateManageService templateManageService;

    public TemplateController(TemplateManageService templateManageService) {
        this.templateManageService = templateManageService;
    }

    @GetMapping("/list")
    public ApiResponse<java.util.List<TemplateItem>> list() {
        log.info("TemplateController.list >>> 查询模板管理列表");
        return ApiResponse.ok(templateManageService.listTemplates());
    }

    public record TemplateItem(String templateId, String title, String status) {}
}
