package com.chuangda.common.log;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class OperationLogAspect {
    private static final Logger log = LoggerFactory.getLogger(OperationLogAspect.class);

    @Around("execution(* com.chuangda..controller..*(..))")
    public Object aroundController(ProceedingJoinPoint pjp) throws Throwable {
        String method = pjp.getSignature().getDeclaringTypeName() + "." + pjp.getSignature().getName();
        log.info("{} >>> 请求进入", method);
        Object result = pjp.proceed();
        log.info("{} >>> 请求完成", method);
        return result;
    }
}
