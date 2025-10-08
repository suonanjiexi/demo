package com.snjx.demo.config;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.CompletableFuture;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class TraceFrameworkTest {
    
    @Test
    public void testTraceManagerInitialization() {
        TraceManager traceManager = TraceManager.getInstance();
        assertNotNull(traceManager);
        assertTrue(traceManager.isInitialized());
        assertTrue(traceManager.isTracingEnabled());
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
        String result = TraceUtils.trace("test-operation", () -> {
            return "success";
        });
        
        assertEquals("success", result);
    }
    
    @Test
    public void testAsyncTracePropagation() throws Exception {
        // 初始化追踪上下文
        HighPerformanceTraceContext.initTraceContext();
        String originalTraceId = HighPerformanceTraceContext.getTraceId();
        
        CompletableFuture<String> future = TraceUtils.supplyAsync(() -> {
            String traceIdInAsync = HighPerformanceTraceContext.getTraceId();
            return "Trace ID in async: " + traceIdInAsync;
        });
        
        String result = future.get();
        assertTrue(result.contains(originalTraceId));
        
        // 清理追踪上下文
        HighPerformanceTraceContext.clearTraceContext();
    }
    
    @Test
    public void testTraceConfiguration() {
        TraceConfiguration config = new TraceConfiguration(0.5, 50, 3000);
        
        assertEquals(0.5, config.getSamplingRate());
        assertEquals(50, config.getBufferSize());
        assertEquals(3000, config.getFlushIntervalMs());
        assertTrue(config.isEnabled());
        assertTrue(config.isSqlTracingEnabled());
        assertTrue(config.isExceptionTracingEnabled());
    }
    
    @Test
    public void testDefaultTraceSampler() {
        TraceSampler sampler = new DefaultTraceSampler(1.0);
        assertTrue(sampler.shouldSample("test-trace-id"));
        
        TraceSampler zeroSampler = new DefaultTraceSampler(0.0);
        assertFalse(zeroSampler.shouldSample("test-trace-id"));
    }
}