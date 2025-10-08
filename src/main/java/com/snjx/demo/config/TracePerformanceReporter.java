package com.snjx.demo.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * 链路追踪性能报告器
 */
@Component
@RequiredArgsConstructor
@Slf4j
public class TracePerformanceReporter {
    
    private final TracePerformanceMonitor performanceMonitor;
    
    /**
     * 每分钟打印一次性能统计信息
     */
    @Scheduled(fixedRate = 60000) // 60秒
    public void reportPerformance() {
        try {
            performanceMonitor.printPerformanceStats();
        } catch (Exception e) {
            log.error("Error reporting performance stats", e);
        }
    }
}