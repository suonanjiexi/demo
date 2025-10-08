package com.snjx.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * 链路追踪性能监控组件
 */
@Component
@Slf4j
public class TracePerformanceMonitor {
    
    private final ConcurrentHashMap<String, AtomicLong> operationCount = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, AtomicLong> totalDuration = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> maxDuration = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Long> minDuration = new ConcurrentHashMap<>();
    
    /**
     * 记录操作性能数据
     */
    public void recordOperation(String operationName, long duration) {
        operationCount.computeIfAbsent(operationName, k -> new AtomicLong(0)).incrementAndGet();
        totalDuration.computeIfAbsent(operationName, k -> new AtomicLong(0)).addAndGet(duration);
        
        // 更新最大持续时间
        maxDuration.merge(operationName, duration, Math::max);
        
        // 更新最小持续时间
        minDuration.merge(operationName, duration, (oldValue, newValue) -> 
            oldValue == null ? newValue : Math.min(oldValue, newValue));
    }
    
    /**
     * 获取操作的平均持续时间
     */
    public double getAverageDuration(String operationName) {
        AtomicLong count = operationCount.get(operationName);
        AtomicLong total = totalDuration.get(operationName);
        
        if (count == null || total == null || count.get() == 0) {
            return 0.0;
        }
        
        return (double) total.get() / count.get();
    }
    
    /**
     * 获取操作的最大持续时间
     */
    public long getMaxDuration(String operationName) {
        return maxDuration.getOrDefault(operationName, 0L);
    }
    
    /**
     * 获取操作的最小持续时间
     */
    public long getMinDuration(String operationName) {
        return minDuration.getOrDefault(operationName, 0L);
    }
    
    /**
     * 获取操作执行次数
     */
    public long getOperationCount(String operationName) {
        AtomicLong count = operationCount.get(operationName);
        return count != null ? count.get() : 0;
    }
    
    /**
     * 打印性能统计信息
     */
    public void printPerformanceStats() {
        HighPerformanceTraceLogger.info(null, "=== Performance Statistics ===");
        operationCount.forEach((operationName, count) -> {
            long totalCount = count.get();
            double avgDuration = getAverageDuration(operationName);
            long maxDur = getMaxDuration(operationName);
            long minDur = getMinDuration(operationName);
            
            HighPerformanceTraceLogger.info(null, String.format(
                "Operation: %s | Count: %d | Avg: %.2f ms | Max: %d ms | Min: %d ms",
                operationName, totalCount, avgDuration, maxDur, minDur));
        });
    }
    
    /**
     * 重置统计数据
     */
    public void resetStats() {
        operationCount.clear();
        totalDuration.clear();
        maxDuration.clear();
        minDuration.clear();
    }
}