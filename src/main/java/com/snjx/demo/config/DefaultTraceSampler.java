package com.snjx.demo.config;

import java.util.Random;

/**
 * 默认追踪采样器实现
 */
public class DefaultTraceSampler implements TraceSampler {
    
    private final double samplingRate;
    private final Random random = new Random();
    
    public DefaultTraceSampler(double samplingRate) {
        this.samplingRate = samplingRate;
    }
    
    @Override
    public boolean shouldSample(String traceId) {
        // 如果采样率为1.0，则全部采样
        if (samplingRate >= 1.0) {
            return true;
        }
        
        // 如果采样率为0.0，则不采样
        if (samplingRate <= 0.0) {
            return false;
        }
        
        // 使用随机数决定是否采样
        return random.nextDouble() < samplingRate;
    }
    
    /**
     * 获取采样率
     * @return 采样率
     */
    public double getSamplingRate() {
        return samplingRate;
    }
}