package com.snjx.demo.controller;

import com.snjx.demo.config.TraceMetricsCollector;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/trace-metrics")
public class TraceMetricsController {
    
    @GetMapping
    public ResponseEntity<Map<String, Object>> getTraceMetrics() {
        TraceMetricsCollector collector = TraceMetricsCollector.getInstance();
        
        Map<String, Object> metrics = new HashMap<>();
        metrics.put("totalSpans", collector.getTotalSpans());
        metrics.put("successfulSpans", collector.getSuccessfulSpans());
        metrics.put("errorSpans", collector.getErrorSpans());
        metrics.put("successRate", collector.getSuccessRate());
        metrics.put("totalDuration", collector.getTotalDuration());
        metrics.put("averageDuration", collector.getAverageDuration());
        metrics.put("maxDuration", collector.getMaxDuration());
        
        return ResponseEntity.ok(metrics);
    }
    
    @GetMapping("/report")
    public ResponseEntity<String> getTraceMetricsReport() {
        TraceMetricsCollector collector = TraceMetricsCollector.getInstance();
        return ResponseEntity.ok(collector.getMetricsReport());
    }
    
    @GetMapping("/reset")
    public ResponseEntity<Map<String, String>> resetTraceMetrics() {
        TraceMetricsCollector.getInstance().reset();
        Map<String, String> response = new HashMap<>();
        response.put("message", "Trace metrics reset successfully");
        return ResponseEntity.ok(response);
    }
}