package com.chuangda.org.domain;

public record Organization(
        String id,
        String parentId,
        String orgName,
        String orgType,
        String path
) {
}
