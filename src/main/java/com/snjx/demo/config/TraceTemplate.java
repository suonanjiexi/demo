package com.snjx.demo.config;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/**
 * 追踪模板类，提供高级追踪操作API
 */
public class TraceTemplate {
    
    private final TraceConfiguration configuration;
    
    public TraceTemplate() {
        this.configuration = TraceManager.getInstance().getConfiguration();
    }
    
    public TraceTemplate(TraceConfiguration configuration) {
        this.configuration = configuration;
    }
    
    /**
     * 执行带追踪的操作
     */
    public void execute(String operationName, Runnable operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            operation.run();
        } finally {
            span.close();
        }
    }
    
    /**
     * 执行带追踪的带返回值操作
     */
    public <T> T execute(String operationName, Supplier<T> operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            return operation.get();
        } finally {
            span.close();
        }
    }
    
    /**
     * 执行带追踪的操作（带回调）
     */
    public void execute(String operationName, Runnable operation, TraceCallback<Void> callback) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            callback.onStart(span);
            operation.run();
            callback.onSuccess(span, null);
        } catch (Throwable throwable) {
            callback.onError(span, throwable);
            throw throwable;
        } finally {
            callback.onComplete(span);
            span.close();
        }
    }
    
    /**
     * 执行带追踪的带返回值操作（带回调）
     */
    public <T> T execute(String operationName, Supplier<T> operation, TraceCallback<T> callback) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            callback.onStart(span);
            T result = operation.get();
            callback.onSuccess(span, result);
            return result;
        } catch (Throwable throwable) {
            callback.onError(span, throwable);
            throw throwable;
        } finally {
            callback.onComplete(span);
            span.close();
        }
    }
    
    /**
     * 执行带追踪的操作（带参数记录）
     */
    public void executeWithParams(String operationName, Object[] params, Runnable operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            // 记录参数
            if (params != null && params.length > 0) {
                span.addTag("params", java.util.Arrays.toString(params));
            }
            operation.run();
        } finally {
            span.close();
        }
    }
    
    /**
     * 执行带追踪的带返回值操作（带参数和返回值记录）
     */
    public <T> T executeWithParams(String operationName, Object[] params, Supplier<T> operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            // 记录参数
            if (params != null && params.length > 0) {
                span.addTag("params", java.util.Arrays.toString(params));
            }
            
            T result = operation.get();
            
            // 记录返回值
            if (result != null) {
                span.addTag("result", result.toString());
            }
            
            return result;
        } finally {
            span.close();
        }
    }
    
    /**
     * 执行带追踪的异步操作
     */
    public CompletableFuture<Void> executeAsync(String operationName, Runnable operation) {
        return TraceUtils.runAsync(() -> {
            execute(operationName, operation);
        });
    }
    
    /**
     * 执行带追踪的异步带返回值操作
     */
    public <T> CompletableFuture<T> executeAsync(String operationName, Supplier<T> operation) {
        return TraceUtils.supplyAsync(() -> {
            return execute(operationName, operation);
        });
    }
    
    /**
     * 执行带追踪的异步操作（指定执行器）
     */
    public CompletableFuture<Void> executeAsync(String operationName, Runnable operation, Executor executor) {
        return TraceUtils.runAsync(() -> {
            execute(operationName, operation);
        }, executor);
    }
    
    /**
     * 执行带追踪的异步带返回值操作（指定执行器）
     */
    public <T> CompletableFuture<T> executeAsync(String operationName, Supplier<T> operation, Executor executor) {
        return TraceUtils.supplyAsync(() -> {
            return execute(operationName, operation);
        }, executor);
    }
    
    /**
     * 创建子追踪操作
     */
    public void executeChild(String operationName, Runnable operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            operation.run();
        } finally {
            span.close();
        }
    }
    
    /**
     * 创建子追踪带返回值操作
     */
    public <T> T executeChild(String operationName, Supplier<T> operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            return operation.get();
        } finally {
            span.close();
        }
    }
    
    /**
     * 获取追踪配置
     */
    public TraceConfiguration getConfiguration() {
        return configuration;
    }
}