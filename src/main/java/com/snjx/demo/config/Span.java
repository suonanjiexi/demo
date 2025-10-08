package com.snjx.demo.config;

import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;

/**
 * 链路追踪跨度
 */
@Getter
@Slf4j
public class Span implements AutoCloseable {
    
    private final String operationName;
    private final String traceId;
    private final String spanId;
    private final String parentSpanId;
    private final long startTime;
    private long endTime;
    private boolean closed = false;
    
    public Span(String operationName, String traceId, String spanId, String parentSpanId) {
        this.operationName = operationName;
        this.traceId = traceId;
        this.spanId = spanId;
        this.parentSpanId = parentSpanId;
        this.startTime = System.currentTimeMillis();
        
        // 设置当前跨度到MDC
        MDC.put("traceId", traceId);
        MDC.put("spanId", spanId);
        
        log.info("[{}] [{}] Start span: {}", traceId, spanId, operationName);
    }
    
    /**
     * 记录事件
     */
    public void logEvent(String event) {
        log.info("[{}] [{}] Span event in '{}': {}", traceId, spanId, operationName, event);
    }
    
    /**
     * 记录异常
     */
    public void logError(String error, Throwable throwable) {
        log.error("[{}] [{}] Error in span '{}': {}", traceId, spanId, operationName, error, throwable);
    }
    
    /**
     * 关闭跨度
     */
    @Override
    public void close() {
        if (!closed) {
            endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            closed = true;
            
            log.info("[{}] [{}] End span: {} (duration: {} ms)", traceId, spanId, operationName, duration);
            
            // 恢复父跨度的上下文
            if (parentSpanId != null) {
                MDC.put("spanId", parentSpanId);
            }
        }
    }
    
    /**
     * 获取跨度持续时间
     */
    public long getDuration() {
        return closed ? endTime - startTime : System.currentTimeMillis() - startTime;
    }
}