package com.snjx.demo.config;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/**
 * 追踪工具类
 */
public class TraceUtils {
    
    /**
     * 在当前追踪上下文中执行操作
     */
    public static void trace(String operationName, Runnable operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            operation.run();
        } catch (Exception e) {
            span.logError("Operation failed", e);
            throw e;
        } finally {
            span.close();
        }
    }
    
    /**
     * 在当前追踪上下文中执行带返回值的操作
     */
    public static <T> T trace(String operationName, Supplier<T> operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            return operation.get();
        } catch (Exception e) {
            span.logError("Operation failed", e);
            throw e;
        } finally {
            span.close();
        }
    }
    
    /**
     * 创建子跨度并执行操作
     */
    public static void traceChild(String operationName, Runnable operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            operation.run();
        } catch (Exception e) {
            span.logError("Child operation failed", e);
            throw e;
        } finally {
            span.close();
        }
    }
    
    /**
     * 创建子跨度并执行带返回值的操作
     */
    public static <T> T traceChild(String operationName, Supplier<T> operation) {
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        try {
            return operation.get();
        } catch (Exception e) {
            span.logError("Child operation failed", e);
            throw e;
        } finally {
            span.close();
        }
    }
    
    /**
     * 创建带追踪上下文传播的CompletableFuture
     */
    public static <T> CompletableFuture<T> supplyAsync(Supplier<T> supplier) {
        return TraceContextPropagator.supplyAsync(supplier);
    }
    
    /**
     * 创建带追踪上下文传播的CompletableFuture（指定执行器）
     */
    public static <T> CompletableFuture<T> supplyAsync(Supplier<T> supplier, Executor executor) {
        return TraceContextPropagator.supplyAsync(supplier, executor);
    }
    
    /**
     * 创建带追踪上下文传播的CompletableFuture（Runnable版本）
     */
    public static CompletableFuture<Void> runAsync(Runnable runnable) {
        return TraceContextPropagator.runAsync(runnable);
    }
    
    /**
     * 创建带追踪上下文传播的CompletableFuture（Runnable版本，指定执行器）
     */
    public static CompletableFuture<Void> runAsync(Runnable runnable, Executor executor) {
        return TraceContextPropagator.runAsync(runnable, executor);
    }
    
    /**
     * 获取当前追踪ID
     */
    public static String getCurrentTraceId() {
        return HighPerformanceTraceContext.getTraceId();
    }
    
    /**
     * 获取当前跨度ID
     */
    public static String getCurrentSpanId() {
        return HighPerformanceTraceContext.getSpanId();
    }
}