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
     * 记录信息日志
     */
    public static void info(String message) {
        HighPerformanceTraceLogger.info(null, message);
    }
    
    /**
     * 记录错误日志
     */
    public static void error(String message) {
        HighPerformanceTraceLogger.error(null, message);
    }
    
    /**
     * 记录错误日志（带异常）
     */
    public static void error(String message, Exception e) {
        HighPerformanceTraceLogger.error(null, message, e);
    }
    
    /**
     * 记录警告日志
     */
    public static void warn(String message) {
        HighPerformanceTraceLogger.warn(null, message);
    }
    
    /**
     * 记录调试日志
     */
    public static void debug(String message) {
        HighPerformanceTraceLogger.debug(null, message);
    }
    
    /**
     * 记录事件
     */
    public static void logEvent(String event) {
        // 获取当前跨度并记录事件
        // 注意：这种方法在没有活动跨度时不会记录任何内容
    }
    
    /**
     * 添加标签
     */
    public static void addTag(String key, String value) {
        // 获取当前跨度并添加标签
        // 注意：这种方法在没有活动跨度时不会添加任何标签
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