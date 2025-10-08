package com.snjx.demo.config;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BasicTraceTest {
    
    @BeforeAll
    static void setUp() {
        // 初始化追踪管理器
        TraceManager traceManager = TraceManager.getInstance();
        if (!traceManager.isInitialized()) {
            TraceConfiguration configuration = new TraceConfiguration();
            traceManager.initialize(configuration);
        }
    }
    
    @Test
    public void testTraceContextCreation() {
        // 初始化追踪上下文
        HighPerformanceTraceContext.initTraceContext();
        
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        assertNotNull(traceId);
        assertNotNull(spanId);
        
        // 清理追踪上下文
        HighPerformanceTraceContext.clearTraceContext();
    }
    
    @Test
    public void testSpanCreationAndClosing() {
        // 初始化追踪上下文
        HighPerformanceTraceContext.initTraceContext();
        
        SpanBuilder builder = SpanBuilder.create("test-operation");
        LightweightSpan span = builder.build();
        
        assertNotNull(span);
        assertNotNull(span.getTraceId());
        assertNotNull(span.getSpanId());
        assertFalse(span.isClosed());
        
        span.close();
        assertTrue(span.isClosed());
        
        // 清理追踪上下文
        HighPerformanceTraceContext.clearTraceContext();
    }
    
    @Test
    public void testTraceUtils() {
        // 初始化追踪上下文
        HighPerformanceTraceContext.initTraceContext();
        
        String result = TraceUtils.trace("test-operation", () -> {
            return "success";
        });
        
        assertEquals("success", result);
        
        // 清理追踪上下文
        HighPerformanceTraceContext.clearTraceContext();
    }
    
    @Test
    public void testTraceMetricsCollector() {
        TraceMetricsCollector collector = TraceMetricsCollector.getInstance();
        
        // 重置指标
        collector.reset();
        
        // 检查初始状态
        assertEquals(0, collector.getTotalSpans());
        assertEquals(0, collector.getSuccessfulSpans());
        assertEquals(0, collector.getErrorSpans());
    }
}