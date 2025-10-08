package com.snjx.demo.controller;

import com.snjx.demo.config.HighPerformanceTraceContext;
import com.snjx.demo.config.HighPerformanceTraceTemplate;
import com.snjx.demo.config.TraceToolkit;
import com.snjx.demo.dto.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/high-performance-trace")
@RequiredArgsConstructor
@Slf4j
public class HighPerformanceTraceController {
    
    @GetMapping("/demo")
    public ApiResponse<String> traceDemo() {
        String result = HighPerformanceTraceTemplate.execute("high-performance-demo", () -> {
            // 模拟业务逻辑
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "High performance trace demo completed";
        });
        
        return ApiResponse.success(result);
    }
    
    @GetMapping("/async")
    public ApiResponse<String> asyncTraceDemo() {
        CompletableFuture<String> future = TraceToolkit.supplyAsync(() -> {
            // 在异步线程中执行带追踪的操作
            return HighPerformanceTraceTemplate.execute("async-operation", () -> {
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                return "Async operation completed";
            });
        });
        
        return ApiResponse.success("Async trace demo started", "Task running in background");
    }
    
    @GetMapping("/context")
    public ApiResponse<String> contextTraceDemo() {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        return ApiResponse.success("Current trace context", 
            "TraceId: " + traceId + ", SpanId: " + spanId);
    }
}