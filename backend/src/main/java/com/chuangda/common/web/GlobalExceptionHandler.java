package com.chuangda.common.web;

import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ApiResponse<Void> handleValidation(MethodArgumentNotValidException ex) {
        log.warn("GlobalExceptionHandler.handleValidation >>> {}", ex.getMessage());
        return ApiResponse.fail("参数校验失败");
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ApiResponse<Void> handleConstraint(ConstraintViolationException ex) {
        log.warn("GlobalExceptionHandler.handleConstraint >>> {}", ex.getMessage());
        return ApiResponse.fail("请求参数不合法");
    }

    @ExceptionHandler(Exception.class)
    public ApiResponse<Void> handleAny(Exception ex) {
        log.error("GlobalExceptionHandler.handleAny >>> 未处理异常", ex);
        return ApiResponse.fail("系统异常，请稍后重试");
    }
}
