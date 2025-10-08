package com.snjx.demo.config;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * 追踪数据缓冲区
 */
public class TraceBuffer {
    
    private final ConcurrentLinkedQueue<LightweightSpan> buffer = new ConcurrentLinkedQueue<>();
    private final TraceExporter exporter;
    private final int bufferSize;
    private final ScheduledExecutorService scheduler;
    private final long flushIntervalMs;
    
    public TraceBuffer(TraceExporter exporter, int bufferSize, long flushIntervalMs) {
        this.exporter = exporter;
        this.bufferSize = bufferSize;
        this.flushIntervalMs = flushIntervalMs;
        this.scheduler = Executors.newSingleThreadScheduledExecutor();
        
        // 启动定期刷新任务
        startFlushTask();
    }
    
    /**
     * 添加追踪跨度到缓冲区
     * @param span 追踪跨度
     */
    public void addSpan(LightweightSpan span) {
        buffer.offer(span);
        
        // 如果缓冲区已满，立即刷新
        if (buffer.size() >= bufferSize) {
            flush();
        }
    }
    
    /**
     * 刷新缓冲区中的数据
     */
    public void flush() {
        if (buffer.isEmpty()) {
            return;
        }
        
        // 获取当前缓冲区中的所有数据
        List<LightweightSpan> spansToExport = new ArrayList<>();
        int count = 0;
        while (count < bufferSize && !buffer.isEmpty()) {
            LightweightSpan span = buffer.poll();
            if (span != null && span.isClosed()) {
                spansToExport.add(span);
                count++;
            }
        }
        
        // 导出数据
        if (!spansToExport.isEmpty()) {
            try {
                exporter.export(spansToExport);
            } catch (Exception e) {
                HighPerformanceTraceLogger.error(null, "Failed to export trace spans", e);
            }
        }
    }
    
    /**
     * 启动定期刷新任务
     */
    private void startFlushTask() {
        scheduler.scheduleAtFixedRate(this::flush, flushIntervalMs, flushIntervalMs, TimeUnit.MILLISECONDS);
    }
    
    /**
     * 关闭缓冲区
     */
    public void close() {
        // 刷新剩余数据
        flush();
        
        // 关闭调度器
        scheduler.shutdown();
        try {
            if (!scheduler.awaitTermination(5, TimeUnit.SECONDS)) {
                scheduler.shutdownNow();
            }
        } catch (InterruptedException e) {
            scheduler.shutdownNow();
            Thread.currentThread().interrupt();
        }
        
        // 关闭导出器
        exporter.close();
    }
    
    /**
     * 获取缓冲区大小
     * @return 缓冲区中的跨度数量
     */
    public int size() {
        return buffer.size();
    }
}