package com.snjx.demo.config;

/**
 * 追踪采样器接口
 */
public interface TraceSampler {
    
    /**
     * 判断是否应该采样当前请求
     * @param traceId 追踪ID
     * @return true表示采样，false表示不采样
     */
    boolean shouldSample(String traceId);
}