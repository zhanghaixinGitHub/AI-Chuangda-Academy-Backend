package com.chuangda.learning.domain;

public record Course(
        String id,
        String courseCode,
        String courseName,
        String category,
        String level,
        String publishStatus,
        String coverUrl
) {
}
