package com.snjx.demo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 链路追踪配置属性
 */
@Data
@Component
@ConfigurationProperties(prefix = "trace")
public class TraceProperties {
    
    /**
     * 是否启用链路追踪
     */
    private boolean enabled = true;
    
    /**
     * 采样率 (0.0 - 1.0)
     */
    private double sampleRate = 1.0;
    
    /**
     * 是否记录方法参数
     */
    private boolean logParameters = true;
    
    /**
     * 是否记录方法返回值
     */
    private boolean logReturnValue = true;
    
    /**
     * 是否启用性能监控
     */
    private boolean performanceMonitoring = true;
    
    /**
     * 性能报告间隔（毫秒）
     */
    private long performanceReportInterval = 60000; // 1分钟
    
    /**
     * 是否启用异步上下文传播
     */
    private boolean asyncContextPropagation = true;
    
    /**
     * 追踪ID长度
     */
    private int traceIdLength = 16;
    
    /**
     * 跨度ID长度
     */
    private int spanIdLength = 16;
}