package com.snjx.demo.config;

import lombok.extern.slf4j.Slf4j;

/**
 * 高性能链路追踪日志记录器
 */
@Slf4j
public class HighPerformanceTraceLogger {
    
    /**
     * 记录信息日志
     */
    public static void info(LightweightSpan span, String message) {
        if (span != null) {
            log.info("[{}][{}] {}", span.getTraceId(), span.getSpanId(), message);
        } else {
            log.info("{}", message);
        }
    }
    
    /**
     * 记录调试日志
     */
    public static void debug(LightweightSpan span, String message) {
        if (span != null) {
            log.debug("[{}][{}] {}", span.getTraceId(), span.getSpanId(), message);
        } else {
            log.debug("{}", message);
        }
    }
    
    /**
     * 记录警告日志
     */
    public static void warn(LightweightSpan span, String message) {
        if (span != null) {
            log.warn("[{}][{}] {}", span.getTraceId(), span.getSpanId(), message);
        } else {
            log.warn("{}", message);
        }
    }
    
    /**
     * 记录错误日志
     */
    public static void error(LightweightSpan span, String message, Throwable throwable) {
        if (span != null) {
            log.error("[{}][{}] {}", span.getTraceId(), span.getSpanId(), message, throwable);
        } else {
            log.error("{}", message, throwable);
        }
    }
    
    /**
     * 记录错误日志
     */
    public static void error(LightweightSpan span, String message) {
        if (span != null) {
            log.error("[{}][{}] {}", span.getTraceId(), span.getSpanId(), message);
        } else {
            log.error("{}", message);
        }
    }
}