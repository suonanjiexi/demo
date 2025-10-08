package com.snjx.demo.config;

/**
 * 追踪范围，实现AutoCloseable接口，支持try-with-resources
 */
public class TraceScope implements AutoCloseable {
    
    private final LightweightSpan span;
    private boolean closed = false;
    
    public TraceScope(LightweightSpan span) {
        this.span = span;
        this.span.logEvent("Trace scope started");
    }
    
    /**
     * 获取跨度
     */
    public LightweightSpan getSpan() {
        return span;
    }
    
    /**
     * 添加标签
     */
    public TraceScope withTag(String key, String value) {
        if (!closed) {
            span.addTag(key, value);
        }
        return this;
    }
    
    /**
     * 记录事件
     */
    public TraceScope logEvent(String event) {
        if (!closed) {
            span.logEvent(event);
        }
        return this;
    }
    
    /**
     * 记录异常
     */
    public TraceScope logError(String error, Throwable throwable) {
        if (!closed) {
            span.logError(error, throwable);
        }
        return this;
    }
    
    /**
     * 创建子范围
     */
    public TraceScope childScope(String operationName) {
        if (!closed) {
            SpanBuilder builder = SpanBuilder.create(operationName);
            LightweightSpan childSpan = builder.build();
            return new TraceScope(childSpan);
        }
        throw new IllegalStateException("Cannot create child scope from closed scope");
    }
    
    /**
     * 检查是否已关闭
     */
    public boolean isClosed() {
        return closed;
    }
    
    /**
     * 关闭追踪范围
     */
    @Override
    public void close() {
        if (!closed) {
            closed = true;
            span.close();
        }
    }
}