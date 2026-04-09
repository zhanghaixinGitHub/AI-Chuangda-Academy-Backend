package com.chuangda.org.service;

import com.chuangda.org.controller.OrgController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrgManageService {
    private static final Logger log = LoggerFactory.getLogger(OrgManageService.class);

    public List<OrgController.EmployeeItem> listEmployees() {
        log.info("OrgManageService.listEmployees >>> 查询组织员工数据");
        return List.of(
                new OrgController.EmployeeItem("E-001", "管理员", "admin", "研发中心", "启用"),
                new OrgController.EmployeeItem("E-002", "运营管理员", "yxtadmin", "运营中心", "启用")
        );
    }
}
