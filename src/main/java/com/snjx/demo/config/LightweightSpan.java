package com.snjx.demo.config;

import lombok.Getter;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.context.ApplicationEventPublisherAware;

/**
 * 轻量级追踪跨度实现
 */
@Getter
public class LightweightSpan implements TraceContext, ApplicationEventPublisherAware {
    private final String operationName;
    private final String traceId;
    private final String spanId;
    private final String parentSpanId;
    private final long startTime;
    private long endTime;
    private boolean closed = false;
    private ApplicationEventPublisher eventPublisher;
    
    public LightweightSpan(String operationName, String traceId, String spanId, String parentSpanId) {
        this.operationName = operationName;
        this.traceId = traceId;
        this.spanId = spanId;
        this.parentSpanId = parentSpanId;
        this.startTime = System.currentTimeMillis();
        
        // 记录跨度创建
        TraceMetricsCollector.getInstance().recordSpanCreated();
        
        // 发布跨度开始事件
        if (eventPublisher != null) {
            eventPublisher.publishEvent(TraceEvent.spanStarted(this, operationName, traceId, spanId));
        }
    }
    
    @Override
    public void setApplicationEventPublisher(ApplicationEventPublisher applicationEventPublisher) {
        this.eventPublisher = applicationEventPublisher;
    }
    
    /**
     * 添加标签
     */
    @Override
    public void addTag(String key, String value) {
        // 轻量级实现，可以记录到日志中
        HighPerformanceTraceLogger.info(this, "Tag added: " + key + "=" + value);
    }
    
    /**
     * 记录事件
     */
    @Override
    public void logEvent(String event) {
        HighPerformanceTraceLogger.info(this, "Event: " + event);
    }
    
    /**
     * 记录异常
     */
    @Override
    public void logError(String error, Throwable throwable) {
        HighPerformanceTraceLogger.error(this, "Error: " + error, throwable);
        // 记录错误跨度
        TraceMetricsCollector.getInstance().recordSpanError(getDuration());
        // 发布跨度错误事件
        if (eventPublisher != null) {
            eventPublisher.publishEvent(TraceEvent.spanError(this, operationName, traceId, spanId, error, throwable));
        }
    }
    
    /**
     * 关闭跨度
     */
    @Override
    public void close() {
        if (!closed) {
            endTime = System.currentTimeMillis();
            closed = true;
            long duration = getDuration();
            HighPerformanceTraceLogger.info(this, "Span closed (duration: " + duration + " ms)");
            
            // 记录成功跨度
            TraceMetricsCollector.getInstance().recordSpanSuccess(duration);
            
            // 发布跨度完成事件
            if (eventPublisher != null) {
                eventPublisher.publishEvent(TraceEvent.spanCompleted(this, operationName, traceId, spanId, duration));
            }
            
            // 将完成的跨度添加到追踪管理器的缓冲区中
            TraceManager.getInstance().addSpan(this);
        }
    }
    
    /**
     * 获取跨度持续时间
     */
    @Override
    public long getDuration() {
        return closed ? endTime - startTime : System.currentTimeMillis() - startTime;
    }
    
    /**
     * 检查是否已关闭
     */
    @Override
    public boolean isClosed() {
        return closed;
    }
    
    /**
     * 获取结束时间
     */
    @Override
    public long getEndTime() {
        return endTime;
    }
}