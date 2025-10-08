package com.snjx.demo.config;

import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

/**
 * 追踪框架应用监听器
 */
@Component
public class TraceApplicationListener implements ApplicationListener<ContextRefreshedEvent> {
    
    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        // 应用启动完成后初始化追踪管理器
        TraceManager traceManager = TraceManager.getInstance();
        if (!traceManager.isInitialized()) {
            TraceConfiguration configuration = new TraceConfiguration();
            traceManager.initialize(configuration);
            HighPerformanceTraceLogger.info(null, "TraceManager initialized on application startup");
        }
    }
}