package com.chuangda.template.service;

import com.chuangda.template.controller.TemplateController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TemplateManageService {
    private static final Logger log = LoggerFactory.getLogger(TemplateManageService.class);

    public List<TemplateController.TemplateItem> listTemplates() {
        log.info("TemplateManageService.listTemplates >>> 查询模板数据");
        return List.of(
                new TemplateController.TemplateItem("M-001", "春节走访慰问方案模板", "已启用"),
                new TemplateController.TemplateItem("M-002", "项目启动会模板", "已启用")
        );
    }
}
