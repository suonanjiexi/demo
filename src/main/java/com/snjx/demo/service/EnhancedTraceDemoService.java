package com.snjx.demo.service;

import com.snjx.demo.config.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class EnhancedTraceDemoService {
    
    /**
     * 演示注解驱动的追踪
     */
    @Traceable("annotation-driven-trace")
    public String annotationDrivenTrace(String input) {
        TraceUtils.logEvent("Processing input: " + input);
        TraceUtils.addTag("input", input);
        
        try {
            // 模拟业务处理
            Thread.sleep(50);
            return "Processed: " + input;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
    
    /**
     * 演示模板驱动的追踪
     */
    public String templateDrivenTrace(String input) {
        TraceTemplate template = new TraceTemplate();
        return template.execute("template-driven-trace", () -> {
            TraceUtils.logEvent("Processing input: " + input);
            TraceUtils.addTag("input", input);
            
            try {
                // 模拟业务处理
                Thread.sleep(50);
                return "Processed: " + input;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        });
    }
    
    /**
     * 演示构建器驱动的追踪
     */
    public String builderDrivenTrace(String input) {
        SpanBuilder builder = SpanBuilder.create("builder-driven-trace")
                .withTag("input", input);
        LightweightSpan span = builder.build();
        
        try (TraceScope scope = new TraceScope(span)) {
            scope.logEvent("Processing input: " + input);
            
            try {
                // 模拟业务处理
                Thread.sleep(50);
                return "Processed: " + input;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                scope.logError("Interrupted", e);
                throw new RuntimeException(e);
            }
        }
    }
    
    /**
     * 演示范围驱动的追踪
     */
    public String scopeDrivenTrace(String input) {
        SpanBuilder builder = SpanBuilder.create("scope-driven-trace");
        LightweightSpan span = builder.build();
        try (TraceScope scope = new TraceScope(span)) {
            scope.withTag("input", input);
            scope.logEvent("Processing input: " + input);
            
            try {
                // 模拟业务处理
                Thread.sleep(50);
                return "Processed: " + input;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                scope.logError("Interrupted", e);
                throw new RuntimeException(e);
            }
        }
    }
    
    /**
     * 演示嵌套追踪
     */
    @Traceable("nested-trace-demo")
    public String nestedTraceDemo(String input) {
        TraceUtils.logEvent("Starting nested trace demo");
        
        // 调用其他带追踪的方法
        String result1 = annotationDrivenTrace(input + "-step1");
        String result2 = templateDrivenTrace(input + "-step2");
        
        TraceUtils.logEvent("Nested trace demo completed");
        return result1 + " | " + result2;
    }
}