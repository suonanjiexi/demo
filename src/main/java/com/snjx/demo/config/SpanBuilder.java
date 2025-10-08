package com.snjx.demo.config;

import java.util.HashMap;
import java.util.Map;

/**
 * 追踪跨度构建器
 */
public class SpanBuilder {
    
    private final String operationName;
    private String traceId;
    private String spanId;
    private String parentSpanId;
    private final Map<String, String> tags = new HashMap<>();
    
    private SpanBuilder(String operationName) {
        this.operationName = operationName;
    }
    
    /**
     * 创建跨度构建器
     */
    public static SpanBuilder create(String operationName) {
        return new SpanBuilder(operationName);
    }
    
    /**
     * 设置追踪ID
     */
    public SpanBuilder withTraceId(String traceId) {
        this.traceId = traceId;
        return this;
    }
    
    /**
     * 设置跨度ID
     */
    public SpanBuilder withSpanId(String spanId) {
        this.spanId = spanId;
        return this;
    }
    
    /**
     * 设置父跨度ID
     */
    public SpanBuilder withParentSpanId(String parentSpanId) {
        this.parentSpanId = parentSpanId;
        return this;
    }
    
    /**
     * 添加标签
     */
    public SpanBuilder withTag(String key, String value) {
        this.tags.put(key, value);
        return this;
    }
    
    /**
     * 构建跨度
     */
    public LightweightSpan build() {
        // 如果没有指定traceId，使用当前上下文的traceId或生成新的
        if (traceId == null) {
            traceId = HighPerformanceTraceContext.getTraceId();
            if (traceId == null) {
                traceId = HighPerformanceTraceContext.generateTraceId();
            }
        }
        
        // 如果没有指定spanId，生成新的
        if (spanId == null) {
            spanId = HighPerformanceTraceContext.generateSpanId();
        }
        
        // 如果没有指定parentSpanId，使用当前上下文的spanId
        if (parentSpanId == null) {
            parentSpanId = HighPerformanceTraceContext.getSpanId();
        }
        
        LightweightSpan span = new LightweightSpan(operationName, traceId, spanId, parentSpanId);
        
        // 添加标签
        tags.forEach(span::addTag);
        
        return span;
    }
}