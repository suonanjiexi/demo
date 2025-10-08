package com.snjx.demo.controller;

import com.snjx.demo.config.TraceManager;
import com.snjx.demo.config.TraceMetricsCollector;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/trace-health")
public class TraceHealthController {
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getTraceHealth() {
        Map<String, Object> health = new HashMap<>();
        
        TraceManager traceManager = TraceManager.getInstance();
        TraceMetricsCollector metricsCollector = TraceMetricsCollector.getInstance();
        
        // 检查追踪管理器状态
        health.put("traceManagerInitialized", traceManager.isInitialized());
        health.put("tracingEnabled", traceManager.isTracingEnabled());
        
        // 检查配置状态
        if (traceManager.isInitialized()) {
            health.put("samplingRate", traceManager.getConfiguration().getSamplingRate());
            health.put("bufferSize", traceManager.getConfiguration().getBufferSize());
        }
        
        // 检查指标收集器状态
        health.put("metricsCollectorActive", true);
        health.put("totalSpansTracked", metricsCollector.getTotalSpans());
        
        // 整体健康状态
        boolean isHealthy = traceManager.isInitialized() && traceManager.isTracingEnabled();
        health.put("healthy", isHealthy);
        
        return ResponseEntity.ok(health);
    }
    
    @GetMapping("/status")
    public ResponseEntity<String> getTraceHealthStatus() {
        TraceManager traceManager = TraceManager.getInstance();
        
        if (traceManager.isInitialized() && traceManager.isTracingEnabled()) {
            return ResponseEntity.ok("OK - Trace framework is healthy and active");
        } else if (traceManager.isInitialized()) {
            return ResponseEntity.ok("WARNING - Trace framework is initialized but tracing is disabled");
        } else {
            return ResponseEntity.ok("ERROR - Trace framework is not initialized");
        }
    }
}