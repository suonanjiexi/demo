package com.snjx.demo.config;

/**
 * 追踪配置类
 */
public class TraceConfiguration {
    
    // 默认采样率 (1.0表示100%采样)
    private double samplingRate = 1.0;
    
    // 追踪缓冲区大小
    private int bufferSize = 100;
    
    // 缓冲区刷新间隔(毫秒)
    private long flushIntervalMs = 5000;
    
    // 是否启用追踪
    private boolean enabled = true;
    
    // 是否启用SQL追踪
    private boolean sqlTracingEnabled = true;
    
    // 是否启用异常追踪
    private boolean exceptionTracingEnabled = true;
    
    public TraceConfiguration() {
    }
    
    public TraceConfiguration(double samplingRate, int bufferSize, long flushIntervalMs) {
        this.samplingRate = samplingRate;
        this.bufferSize = bufferSize;
        this.flushIntervalMs = flushIntervalMs;
    }
    
    // Getters and Setters
    
    public double getSamplingRate() {
        return samplingRate;
    }
    
    public void setSamplingRate(double samplingRate) {
        this.samplingRate = samplingRate;
    }
    
    public int getBufferSize() {
        return bufferSize;
    }
    
    public void setBufferSize(int bufferSize) {
        this.bufferSize = bufferSize;
    }
    
    public long getFlushIntervalMs() {
        return flushIntervalMs;
    }
    
    public void setFlushIntervalMs(long flushIntervalMs) {
        this.flushIntervalMs = flushIntervalMs;
    }
    
    public boolean isEnabled() {
        return enabled;
    }
    
    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
    
    public boolean isSqlTracingEnabled() {
        return sqlTracingEnabled;
    }
    
    public void setSqlTracingEnabled(boolean sqlTracingEnabled) {
        this.sqlTracingEnabled = sqlTracingEnabled;
    }
    
    public boolean isExceptionTracingEnabled() {
        return exceptionTracingEnabled;
    }
    
    public void setExceptionTracingEnabled(boolean exceptionTracingEnabled) {
        this.exceptionTracingEnabled = exceptionTracingEnabled;
    }
}