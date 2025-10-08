package com.snjx.demo.controller;

import com.snjx.demo.config.TraceUtils;
import com.snjx.demo.dto.ApiResponse;
import com.snjx.demo.service.TraceDemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/trace")
@RequiredArgsConstructor
public class TraceDemoController {
    
    private final TraceDemoService traceDemoService;
    
    @GetMapping("/demo")
    public ApiResponse<String> traceDemo(@RequestParam(defaultValue = "test") String input) {
        TraceUtils.info("Received trace demo request with input: " + input);
        
        String result = traceDemoService.performBusinessOperation(input);
        
        TraceUtils.info("Trace demo request completed");
        return ApiResponse.success("Trace demo completed", result);
    }
    
    @GetMapping("/async")
    public ApiResponse<String> asyncTraceDemo() {
        TraceUtils.info("Received async trace demo request");
        
        traceDemoService.performAsyncOperation(() -> {
            // 模拟异步任务
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        
        TraceUtils.info("Async trace demo request processed");
        return ApiResponse.success("Async trace demo started", "Task running in background");
    }
}