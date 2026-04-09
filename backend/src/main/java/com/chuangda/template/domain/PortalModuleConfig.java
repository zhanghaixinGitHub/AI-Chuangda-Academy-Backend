package com.chuangda.template.domain;

public record PortalModuleConfig(
        String id,
        String moduleKey,
        String moduleName,
        boolean visible,
        int sortNo,
        String extJson
) {
}
