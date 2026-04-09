package com.chuangda.points.domain;

public record PointsAccount(
        String id,
        String userId,
        int balance,
        int frozen,
        long version
) {
}
