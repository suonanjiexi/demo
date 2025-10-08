package com.snjx.demo.config;

/**
 * 追踪工厂类，提供统一的追踪对象创建入口
 */
public class TraceFactory {
    
    private static final TraceTemplate DEFAULT_TEMPLATE = new TraceTemplate();
    
    /**
     * 创建追踪模板
     */
    public static TraceTemplate createTemplate() {
        return new TraceTemplate();
    }
    
    /**
     * 创建追踪模板（指定配置）
     */
    public static TraceTemplate createTemplate(TraceConfiguration configuration) {
        return new TraceTemplate(configuration);
    }
    
    /**
     * 获取默认追踪模板
     */
    public static TraceTemplate getDefaultTemplate() {
        return DEFAULT_TEMPLATE;
    }
    
    /**
     * 创建追踪范围
     */
    public static TraceScope createScope(String operationName) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        return new TraceScope(span);
    }
    
    /**
     * 创建子追踪范围
     */
    public static TraceScope createChildScope(String operationName) {
        SpanBuilder builder = SpanBuilder.create(operationName).withParentSpanId(HighPerformanceTraceContext.getSpanId());
        LightweightSpan span = builder.build();
        return new TraceScope(span);
    }
    
    /**
     * 创建跨度构建器
     */
    public static SpanBuilder createSpanBuilder(String operationName) {
        return SpanBuilder.create(operationName);
    }
    
    /**
     * 创建追踪上下文构建器
     */
    public static TraceContextBuilder createTraceContextBuilder() {
        return TraceContextBuilder.create();
    }
}