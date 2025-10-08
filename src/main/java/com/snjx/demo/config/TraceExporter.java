package com.snjx.demo.config;

import java.util.List;

/**
 * 追踪数据导出器接口
 */
public interface TraceExporter {
    
    /**
     * 导出追踪跨度数据
     * @param spans 追踪跨度列表
     */
    void export(List<LightweightSpan> spans);
    
    /**
     * 导出单个追踪跨度
     * @param span 追踪跨度
     */
    void export(LightweightSpan span);
    
    /**
     * 关闭导出器
     */
    void close();
}