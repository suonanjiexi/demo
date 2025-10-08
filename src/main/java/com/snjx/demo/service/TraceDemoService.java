package com.snjx.demo.service;

import com.snjx.demo.config.Span;
import com.snjx.demo.config.TraceContext;
import com.snjx.demo.config.TraceTemplate;
import com.snjx.demo.config.TraceUtils;
import com.snjx.demo.config.Traceable;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TraceDemoService {
    
    private final TraceTemplate traceTemplate;
    
    @Traceable("demo-business-operation")
    public String performBusinessOperation(String input) {
        TraceUtils.info("Starting business operation with input: " + input);
        
        // 模拟业务逻辑
        String result = traceTemplate.execute("process-data", () -> {
            // 模拟数据处理
            try {
                Thread.sleep(100); // 模拟处理时间
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Processed: " + input;
        });
        
        // 创建一个子跨度来执行额外的操作
        try (Span childSpan = TraceContext.createSpan("additional-processing")) {
            childSpan.logEvent("Starting additional processing");
            
            // 模拟额外处理
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            
            childSpan.logEvent("Additional processing completed");
            result += " (with additional processing)";
        }
        
        TraceUtils.info("Business operation completed with result: " + result);
        return result;
    }
    
    public void performAsyncOperation(Runnable task) {
        // 在异步操作中保持追踪上下文
        String traceId = TraceContext.getTraceId();
        String spanId = TraceContext.getSpanId();
        
        new Thread(() -> {
            // 在新线程中恢复追踪上下文
            TraceContext.initTraceContext();
            try {
                TraceUtils.info("Starting async operation");
                task.run();
                TraceUtils.info("Async operation completed");
            } finally {
                TraceContext.clearTraceContext();
            }
        }).start();
    }
}