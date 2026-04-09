package com.chuangda.common.event;

public record DomainEvent(String type, String userId, String bizId, int value) {
}
