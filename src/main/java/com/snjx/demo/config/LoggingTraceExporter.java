package com.snjx.demo.config;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * 基于日志的追踪数据导出器
 */
public class LoggingTraceExporter implements TraceExporter {
    
    private static final Logger logger = LoggerFactory.getLogger(LoggingTraceExporter.class);
    
    @Override
    public void export(List<LightweightSpan> spans) {
        for (LightweightSpan span : spans) {
            export(span);
        }
    }
    
    @Override
    public void export(LightweightSpan span) {
        logger.info("TraceSpan: traceId={}, spanId={}, operation={}, startTime={}, duration={}ms",
                span.getTraceId(), span.getSpanId(), span.getOperationName(), 
                span.getStartTime(), span.getDuration());
    }
    
    @Override
    public void close() {
        // 日志导出器不需要特殊关闭操作
        logger.info("LoggingTraceExporter closed");
    }
}