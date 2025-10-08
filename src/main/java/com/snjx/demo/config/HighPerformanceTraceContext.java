package com.snjx.demo.config;

import java.util.UUID;

/**
 * 高性能链路追踪上下文管理器
 * 使用ThreadLocal避免MDC的性能开销
 */
public class HighPerformanceTraceContext {
    
    /**
     * 追踪上下文数据
     */
    public static class TraceContextData {
        private final String traceId;
        private final String spanId;
        private final long startTime;
        
        public TraceContextData(String traceId, String spanId) {
            this.traceId = traceId;
            this.spanId = spanId;
            this.startTime = System.currentTimeMillis();
        }
        
        public String getTraceId() {
            return traceId;
        }
        
        public String getSpanId() {
            return spanId;
        }
        
        public long getStartTime() {
            return startTime;
        }
    }
    
    /**
     * 初始化追踪上下文
     */
    public static void initTraceContext() {
        String traceId = generateTraceId();
        String spanId = generateSpanId();
        
        // 检查是否应该采样此追踪
        if (TraceManager.getInstance().shouldSample(traceId)) {
            TraceContextStack.pushContext(new TraceContextData(traceId, spanId));
        }
    }
    
    /**
     * 清理追踪上下文
     */
    public static void clearTraceContext() {
        TraceContextStack.popContext();
        if (TraceContextStack.isEmpty()) {
            TraceContextStack.clear();
        }
    }
    
    /**
     * 获取当前追踪上下文
     */
    public static TraceContextData getCurrentContext() {
        return TraceContextStack.getCurrentContext();
    }
    
    /**
     * 获取当前追踪ID
     */
    public static String getTraceId() {
        TraceContextData context = TraceContextStack.getCurrentContext();
        return context != null ? context.getTraceId() : null;
    }
    
    /**
     * 获取当前跨度ID
     */
    public static String getSpanId() {
        TraceContextData context = TraceContextStack.getCurrentContext();
        return context != null ? context.getSpanId() : null;
    }
    
    /**
     * 生成新的跨度ID
     */
    public static String generateSpanId() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }
    
    /**
     * 生成追踪ID
     */
    public static String generateTraceId() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }
}