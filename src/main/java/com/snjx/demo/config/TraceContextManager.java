package com.snjx.demo.config;

/**
 * 追踪上下文管理器
 */
public class TraceContextManager {
    
    /**
     * 创建新的追踪上下文
     */
    public static TraceContext createTraceContext(String operationName) {
        return TraceContextBuilder.create()
                .withOperationName(operationName)
                .build();
    }
    
    /**
     * 创建子追踪上下文
     */
    public static TraceContext createChildTraceContext(String operationName) {
        String parentSpanId = HighPerformanceTraceContext.getSpanId();
        String traceId = HighPerformanceTraceContext.getTraceId();
        
        return TraceContextBuilder.create()
                .withTraceId(traceId)
                .withParentSpanId(parentSpanId)
                .withOperationName(operationName)
                .build();
    }
    
    /**
     * 激活追踪上下文
     */
    public static void activateTraceContext(TraceContext context) {
        // 对于轻量级实现，我们不需要特殊处理
        // 在更复杂的实现中，可能需要将上下文存储到ThreadLocal中
    }
    
    /**
     * 停用追踪上下文
     */
    public static void deactivateTraceContext(TraceContext context) {
        // 对于轻量级实现，我们不需要特殊处理
    }
    
    /**
     * 获取当前激活的追踪上下文
     */
    public static TraceContext getCurrentTraceContext() {
        // 在这个轻量级实现中，我们直接从HighPerformanceTraceContext获取
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        if (traceId == null || spanId == null) {
            return null;
        }
        
        // 注意：这是一个简化的实现，实际情况下可能需要更多的上下文信息
        return new LightweightSpan("current-context", traceId, spanId, null);
    }
    
    /**
     * 检查是否存在激活的追踪上下文
     */
    public static boolean hasActiveTraceContext() {
        return HighPerformanceTraceContext.getTraceId() != null && 
               HighPerformanceTraceContext.getSpanId() != null;
    }
}