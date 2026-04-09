package com.chuangda.knowledge.domain;

public record KnowledgeDoc(
        String id,
        String title,
        String docType,
        String sourcePath,
        String tags,
        String status
) {
}
