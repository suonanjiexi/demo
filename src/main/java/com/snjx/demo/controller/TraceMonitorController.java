package com.snjx.demo.controller;

import com.snjx.demo.config.TraceConfiguration;
import com.snjx.demo.config.TraceManager;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/trace-monitor")
public class TraceMonitorController {
    
    @GetMapping("/status")
    public ResponseEntity<Map<String, Object>> getTraceStatus() {
        Map<String, Object> status = new HashMap<>();
        
        TraceManager traceManager = TraceManager.getInstance();
        status.put("initialized", traceManager.isInitialized());
        status.put("tracingEnabled", traceManager.isTracingEnabled());
        
        if (traceManager.isInitialized()) {
            TraceConfiguration config = traceManager.getConfiguration();
            status.put("samplingRate", config.getSamplingRate());
            status.put("bufferSize", config.getBufferSize());
            status.put("flushIntervalMs", config.getFlushIntervalMs());
            status.put("sqlTracingEnabled", config.isSqlTracingEnabled());
            status.put("exceptionTracingEnabled", config.isExceptionTracingEnabled());
        }
        
        return ResponseEntity.ok(status);
    }
    
    @GetMapping("/enable")
    public ResponseEntity<Map<String, String>> enableTracing() {
        TraceManager.getInstance().enableTracing();
        Map<String, String> response = new HashMap<>();
        response.put("message", "Tracing enabled successfully");
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/disable")
    public ResponseEntity<Map<String, String>> disableTracing() {
        TraceManager.getInstance().disableTracing();
        Map<String, String> response = new HashMap<>();
        response.put("message", "Tracing disabled successfully");
        return ResponseEntity.ok(response);
    }
}