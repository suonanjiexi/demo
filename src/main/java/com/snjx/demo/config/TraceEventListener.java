package com.snjx.demo.config;

import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

/**
 * 追踪事件监听器
 */
@Component
public class TraceEventListener implements ApplicationListener<TraceEvent> {
    
    @Override
    public void onApplicationEvent(TraceEvent event) {
        // 处理追踪事件
        switch (event.getEventType()) {
            case SPAN_STARTED:
                handleSpanStarted(event);
                break;
            case SPAN_COMPLETED:
                handleSpanCompleted(event);
                break;
            case SPAN_ERROR:
                handleSpanError(event);
                break;
            default:
                // 处理未知事件类型
                HighPerformanceTraceLogger.warn(null, "Unknown trace event type: " + event.getEventType());
                break;
        }
    }
    
    /**
     * 处理跨度开始事件
     */
    private void handleSpanStarted(TraceEvent event) {
        HighPerformanceTraceLogger.info(null, "Span started: " + event.getOperationName() + 
            " (TraceId: " + event.getTraceId() + ", SpanId: " + event.getSpanId() + ")");
    }
    
    /**
     * 处理跨度完成事件
     */
    private void handleSpanCompleted(TraceEvent event) {
        HighPerformanceTraceLogger.info(null, "Span completed: " + event.getOperationName() + 
            " (Duration: " + event.getDuration() + "ms, TraceId: " + event.getTraceId() + 
            ", SpanId: " + event.getSpanId() + ")");
    }
    
    /**
     * 处理跨度错误事件
     */
    private void handleSpanError(TraceEvent event) {
        HighPerformanceTraceLogger.error(null, "Span error: " + event.getOperationName() + 
            " (Error: " + event.getError() + ", TraceId: " + event.getTraceId() + 
            ", SpanId: " + event.getSpanId() + ")", event.getThrowable());
    }
}