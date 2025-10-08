package com.snjx.demo.config;

import org.springframework.beans.factory.annotation.Autowired;

import java.util.function.Supplier;

/**
 * 高性能链路追踪模板类
 */
public class HighPerformanceTraceTemplate {
    
    private static TraceMetricsCollector metricsCollector;
    
    @Autowired
    public void setMetricsCollector(TraceMetricsCollector metricsCollector) {
        HighPerformanceTraceTemplate.metricsCollector = metricsCollector;
    }
    
    /**
     * 执行带追踪的操作
     */
    public static <T> T execute(String operationName, Supplier<T> operation) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        if (traceId == null) {
            // 如果没有追踪上下文，初始化一个
            HighPerformanceTraceContext.initTraceContext();
            traceId = HighPerformanceTraceContext.getTraceId();
        }
        
        String spanId = HighPerformanceTraceContext.generateSpanId();
        LightweightSpan span = new LightweightSpan(operationName, traceId, spanId, HighPerformanceTraceContext.getSpanId());
        
        long startTime = System.currentTimeMillis();
        try {
            span.logEvent("Operation started");
            T result = operation.get();
            span.logEvent("Operation completed");
            return result;
        } catch (Exception e) {
            span.logError("Operation failed", e);
            throw e;
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            span.close();
            
            // 收集指标
            if (metricsCollector != null) {
                metricsCollector.recordOperation(operationName, duration);
            }
        }
    }
    
    /**
     * 执行带追踪的无返回值操作
     */
    public static void execute(String operationName, Runnable operation) {
        String traceId = HighPerformanceTraceContext.getTraceId();
        if (traceId == null) {
            // 如果没有追踪上下文，初始化一个
            HighPerformanceTraceContext.initTraceContext();
            traceId = HighPerformanceTraceContext.getTraceId();
        }
        
        String spanId = HighPerformanceTraceContext.generateSpanId();
        LightweightSpan span = new LightweightSpan(operationName, traceId, spanId, HighPerformanceTraceContext.getSpanId());
        
        long startTime = System.currentTimeMillis();
        try {
            span.logEvent("Operation started");
            operation.run();
            span.logEvent("Operation completed");
        } catch (Exception e) {
            span.logError("Operation failed", e);
            throw e;
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            span.close();
            
            // 收集指标
            if (metricsCollector != null) {
                metricsCollector.recordOperation(operationName, duration);
            }
        }
    }
}