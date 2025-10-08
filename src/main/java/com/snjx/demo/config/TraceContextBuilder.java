package com.snjx.demo.config;

/**
 * 追踪上下文构建器
 */
public class TraceContextBuilder {
    
    private String traceId;
    private String spanId;
    private String parentSpanId;
    private String operationName;
    private long startTime;
    
    private TraceContextBuilder() {
        this.startTime = System.currentTimeMillis();
    }
    
    /**
     * 创建追踪上下文构建器
     */
    public static TraceContextBuilder create() {
        return new TraceContextBuilder();
    }
    
    /**
     * 设置追踪ID
     */
    public TraceContextBuilder withTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }
    
    /**
     * 设置跨度ID
     */
    public TraceContextBuilder withSpanId(String spanId) {
        this.spanId = spanId;
        return this;
    }
    
    /**
     * 设置父跨度ID
     */
    public TraceContextBuilder withParentSpanId(String parentSpanId) {
        this.parentSpanId = parentSpanId;
        return this;
    }
    
    /**
     * 设置操作名称
     */
    public TraceContextBuilder withOperationName(String operationName) {
        this.operationName = operationName;
        return this;
    }
    
    /**
     * 设置开始时间
     */
    public TraceContextBuilder withStartTime(long startTime) {
        this.startTime = startTime;
        return this;
    }
    
    /**
     * 构建追踪上下文
     */
    public TraceContext build() {
        // 如果没有指定traceId，生成新的
        if (traceId == null) {
            traceId = HighPerformanceTraceContext.generateTraceId();
        }
        
        // 如果没有指定spanId，生成新的
        if (spanId == null) {
            spanId = HighPerformanceTraceContext.generateSpanId();
        }
        
        // 如果没有指定操作名称，使用默认名称
        if (operationName == null) {
            operationName = "unnamed-operation";
        }
        
        return new LightweightSpan(operationName, traceId, spanId, parentSpanId);
    }
}