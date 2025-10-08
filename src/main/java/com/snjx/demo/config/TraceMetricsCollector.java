package com.snjx.demo.config;

import java.util.concurrent.atomic.AtomicLong;

/**
 * 追踪指标收集器
 */
public class TraceMetricsCollector {
    
    private static final TraceMetricsCollector INSTANCE = new TraceMetricsCollector();
    
    // 追踪跨度总数
    private final AtomicLong totalSpans = new AtomicLong(0);
    
    // 成功完成的跨度数
    private final AtomicLong successfulSpans = new AtomicLong(0);
    
    // 出错的跨度数
    private final AtomicLong errorSpans = new AtomicLong(0);
    
    // 总执行时间（毫秒）
    private final AtomicLong totalDuration = new AtomicLong(0);
    
    // 最大执行时间（毫秒）
    private final AtomicLong maxDuration = new AtomicLong(0);
    
    private TraceMetricsCollector() {
    }
    
    public static TraceMetricsCollector getInstance() {
        return INSTANCE;
    }
    
    /**
     * 记录跨度创建
     */
    public void recordSpanCreated() {
        totalSpans.incrementAndGet();
    }
    
    /**
     * 记录跨度成功完成
     */
    public void recordSpanSuccess(long duration) {
        successfulSpans.incrementAndGet();
        totalDuration.addAndGet(duration);
        
        // 更新最大执行时间
        maxDuration.accumulateAndGet(duration, Math::max);
    }
    
    /**
     * 记录跨度出错
     */
    public void recordSpanError(long duration) {
        errorSpans.incrementAndGet();
        totalDuration.addAndGet(duration);
        
        // 更新最大执行时间
        maxDuration.accumulateAndGet(duration, Math::max);
    }
    
    /**
     * 获取总跨度数
     */
    public long getTotalSpans() {
        return totalSpans.get();
    }
    
    /**
     * 获取成功跨度数
     */
    public long getSuccessfulSpans() {
        return successfulSpans.get();
    }
    
    /**
     * 获取出错跨度数
     */
    public long getErrorSpans() {
        return errorSpans.get();
    }
    
    /**
     * 获取总执行时间
     */
    public long getTotalDuration() {
        return totalDuration.get();
    }
    
    /**
     * 获取最大执行时间
     */
    public long getMaxDuration() {
        return maxDuration.get();
    }
    
    /**
     * 获取平均执行时间
     */
    public double getAverageDuration() {
        long total = totalSpans.get();
        return total > 0 ? (double) totalDuration.get() / total : 0.0;
    }
    
    /**
     * 获取成功率
     */
    public double getSuccessRate() {
        long total = totalSpans.get();
        return total > 0 ? (double) successfulSpans.get() / total : 0.0;
    }
    
    /**
     * 重置所有指标
     */
    public void reset() {
        totalSpans.set(0);
        successfulSpans.set(0);
        errorSpans.set(0);
        totalDuration.set(0);
        maxDuration.set(0);
    }
    
    /**
     * 获取指标报告
     */
    public String getMetricsReport() {
        return String.format(
            "Trace Metrics Report:\n" +
            "  Total Spans: %d\n" +
            "  Successful Spans: %d\n" +
            "  Error Spans: %d\n" +
            "  Success Rate: %.2f%%\n" +
            "  Total Duration: %d ms\n" +
            "  Average Duration: %.2f ms\n" +
            "  Max Duration: %d ms",
            getTotalSpans(),
            getSuccessfulSpans(),
            getErrorSpans(),
            getSuccessRate() * 100,
            getTotalDuration(),
            getAverageDuration(),
            getMaxDuration()
        );
    }
}