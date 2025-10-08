package com.snjx.demo.config;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * 追踪管理器
 */
public class TraceManager {
    
    private static final TraceManager INSTANCE = new TraceManager();
    
    private final AtomicBoolean initialized = new AtomicBoolean(false);
    private TraceConfiguration configuration;
    private TraceSampler sampler;
    private TraceExporter exporter;
    private TraceBuffer buffer;
    private AtomicBoolean tracingEnabled = new AtomicBoolean(true);
    
    private TraceManager() {
    }
    
    public static TraceManager getInstance() {
        return INSTANCE;
    }
    
    /**
     * 初始化追踪管理器
     * @param configuration 追踪配置
     */
    public synchronized void initialize(TraceConfiguration configuration) {
        if (initialized.compareAndSet(false, true)) {
            this.configuration = configuration;
            this.sampler = new DefaultTraceSampler(configuration.getSamplingRate());
            
            // 创建导出器
            this.exporter = new LoggingTraceExporter();
            
            // 创建缓冲区
            this.buffer = new TraceBuffer(exporter, configuration.getBufferSize(), 
                    configuration.getFlushIntervalMs());
            
            // 设置追踪启用状态
            this.tracingEnabled.set(configuration.isEnabled());
            
            HighPerformanceTraceLogger.info(null, "TraceManager initialized with configuration: " + configuration.getSamplingRate());
        }
    }
    
    /**
     * 获取追踪配置
     * @return 追踪配置
     */
    public TraceConfiguration getConfiguration() {
        return configuration;
    }
    
    /**
     * 获取追踪采样器
     * @return 追踪采样器
     */
    public TraceSampler getSampler() {
        return sampler;
    }
    
    /**
     * 获取追踪缓冲区
     * @return 追踪缓冲区
     */
    public TraceBuffer getBuffer() {
        return buffer;
    }
    
    /**
     * 检查是否应该采样当前请求
     * @param traceId 追踪ID
     * @return true表示采样，false表示不采样
     */
    public boolean shouldSample(String traceId) {
        return tracingEnabled.get() && sampler.shouldSample(traceId);
    }
    
    /**
     * 添加追踪跨度到缓冲区
     * @param span 追踪跨度
     */
    public void addSpan(LightweightSpan span) {
        if (tracingEnabled.get() && buffer != null && span.isClosed()) {
            buffer.addSpan(span);
        }
    }
    
    /**
     * 启用追踪
     */
    public void enableTracing() {
        tracingEnabled.set(true);
        HighPerformanceTraceLogger.info(null, "Tracing enabled");
    }
    
    /**
     * 禁用追踪
     */
    public void disableTracing() {
        tracingEnabled.set(false);
        HighPerformanceTraceLogger.info(null, "Tracing disabled");
    }
    
    /**
     * 检查追踪是否启用
     * @return true表示启用，false表示禁用
     */
    public boolean isTracingEnabled() {
        return tracingEnabled.get();
    }
    
    /**
     * 关闭追踪管理器
     */
    public void shutdown() {
        if (initialized.compareAndSet(true, false)) {
            if (buffer != null) {
                buffer.close();
            }
            HighPerformanceTraceLogger.info(null, "TraceManager shutdown");
        }
    }
    
    /**
     * 检查是否已初始化
     * @return true表示已初始化，false表示未初始化
     */
    public boolean isInitialized() {
        return initialized.get();
    }
}