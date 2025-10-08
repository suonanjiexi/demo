package com.snjx.demo.config;

import org.springframework.context.ApplicationEvent;

/**
 * 追踪事件
 */
public class TraceEvent extends ApplicationEvent {
    
    public enum EventType {
        SPAN_STARTED,
        SPAN_COMPLETED,
        SPAN_ERROR
    }
    
    private final EventType eventType;
    private final String operationName;
    private final String traceId;
    private final String spanId;
    private final long duration;
    private final String error;
    private final Throwable throwable;
    
    public TraceEvent(Object source, EventType eventType, String operationName, 
                     String traceId, String spanId, long duration, String error, Throwable throwable) {
        super(source);
        this.eventType = eventType;
        this.operationName = operationName;
        this.traceId = traceId;
        this.spanId = spanId;
        this.duration = duration;
        this.error = error;
        this.throwable = throwable;
    }
    
    public static TraceEvent spanStarted(Object source, String operationName, String traceId, String spanId) {
        return new TraceEvent(source, EventType.SPAN_STARTED, operationName, traceId, spanId, 0, null, null);
    }
    
    public static TraceEvent spanCompleted(Object source, String operationName, String traceId, String spanId, long duration) {
        return new TraceEvent(source, EventType.SPAN_COMPLETED, operationName, traceId, spanId, duration, null, null);
    }
    
    public static TraceEvent spanError(Object source, String operationName, String traceId, String spanId, String error, Throwable throwable) {
        return new TraceEvent(source, EventType.SPAN_ERROR, operationName, traceId, spanId, 0, error, throwable);
    }
    
    // Getters
    public EventType getEventType() {
        return eventType;
    }
    
    public String getOperationName() {
        return operationName;
    }
    
    public String getTraceId() {
        return traceId;
    }
    
    public String getSpanId() {
        return spanId;
    }
    
    public long getDuration() {
        return duration;
    }
    
    public String getError() {
        return error;
    }
    
    public Throwable getThrowable() {
        return throwable;
    }
}