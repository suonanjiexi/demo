package com.snjx.demo.config;

import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.stereotype.Component;

/**
 * 追踪框架关闭监听器
 */
@Component
public class TraceShutdownListener implements ApplicationListener<ContextClosedEvent> {
    
    @Override
    public void onApplicationEvent(ContextClosedEvent event) {
        // 应用关闭时关闭追踪管理器
        TraceManager traceManager = TraceManager.getInstance();
        if (traceManager.isInitialized()) {
            traceManager.shutdown();
            HighPerformanceTraceLogger.info(null, "TraceManager shutdown on application close");
        }
    }
}