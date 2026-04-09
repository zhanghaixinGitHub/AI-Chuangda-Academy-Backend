package com.chuangda.common.log;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BizTraceLogService {
    private static final Logger log = LoggerFactory.getLogger(BizTraceLogService.class);

    public void trace(String biz, String action, String detail) {
        log.info("BizTraceLogService.trace >>> biz={}, action={}, detail={}", biz, action, detail);
    }
}
