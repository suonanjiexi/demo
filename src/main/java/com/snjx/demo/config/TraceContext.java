package com.snjx.demo.config;

/**
 * 追踪上下文接口
 */
public interface TraceContext {
    
    /**
     * 获取追踪ID
     */
    String getTraceId();
    
    /**
     * 获取跨度ID
     */
    String getSpanId();
    
    /**
     * 获取父跨度ID
     */
    String getParentSpanId();
    
    /**
     * 获取开始时间
     */
    long getStartTime();
    
    /**
     * 获取结束时间
     */
    long getEndTime();
    
    /**
     * 检查是否已关闭
     */
    boolean isClosed();
    
    /**
     * 添加标签
     */
    void addTag(String key, String value);
    
    /**
     * 记录事件
     */
    void logEvent(String event);
    
    /**
     * 记录错误
     */
    void logError(String error, Throwable throwable);
    
    /**
     * 关闭追踪上下文
     */
    void close();
    
    /**
     * 获取持续时间
     */
    long getDuration();
}