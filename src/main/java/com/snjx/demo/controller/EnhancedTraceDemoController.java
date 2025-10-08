package com.snjx.demo.controller;

import com.snjx.demo.config.TraceUtils;
import com.snjx.demo.dto.ApiResponse;
import com.snjx.demo.service.EnhancedTraceDemoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/enhanced-trace")
@RequiredArgsConstructor
public class EnhancedTraceDemoController {
    
    private final EnhancedTraceDemoService enhancedTraceDemoService;
    
    @GetMapping("/annotation")
    public ApiResponse<String> annotationDrivenTrace(@RequestParam(defaultValue = "test") String input) {
        TraceUtils.logEvent("Received annotation driven trace request");
        String result = enhancedTraceDemoService.annotationDrivenTrace(input);
        TraceUtils.logEvent("Annotation driven trace request completed");
        return ApiResponse.success(result);
    }
    
    @GetMapping("/template")
    public ApiResponse<String> templateDrivenTrace(@RequestParam(defaultValue = "test") String input) {
        TraceUtils.logEvent("Received template driven trace request");
        String result = enhancedTraceDemoService.templateDrivenTrace(input);
        TraceUtils.logEvent("Template driven trace request completed");
        return ApiResponse.success(result);
    }
    
    @GetMapping("/builder")
    public ApiResponse<String> builderDrivenTrace(@RequestParam(defaultValue = "test") String input) {
        TraceUtils.logEvent("Received builder driven trace request");
        String result = enhancedTraceDemoService.builderDrivenTrace(input);
        TraceUtils.logEvent("Builder driven trace request completed");
        return ApiResponse.success(result);
    }
    
    @GetMapping("/scope")
    public ApiResponse<String> scopeDrivenTrace(@RequestParam(defaultValue = "test") String input) {
        TraceUtils.logEvent("Received scope driven trace request");
        String result = enhancedTraceDemoService.scopeDrivenTrace(input);
        TraceUtils.logEvent("Scope driven trace request completed");
        return ApiResponse.success(result);
    }
    
    @GetMapping("/nested")
    public ApiResponse<String> nestedTraceDemo(@RequestParam(defaultValue = "test") String input) {
        TraceUtils.logEvent("Received nested trace demo request");
        String result = enhancedTraceDemoService.nestedTraceDemo(input);
        TraceUtils.logEvent("Nested trace demo request completed");
        return ApiResponse.success(result);
    }
}