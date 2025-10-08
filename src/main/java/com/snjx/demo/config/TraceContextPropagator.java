package com.snjx.demo.config;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/**
 * 追踪上下文传播器
 */
public class TraceContextPropagator {
    
    /**
     * 包装Runnable以传播追踪上下文
     */
    public static Runnable wrap(Runnable runnable) {
        // 捕获当前线程的追踪上下文
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        return () -> {
            try {
                // 在新线程中恢复追踪上下文
                if (traceId != null && spanId != null) {
                    HighPerformanceTraceContext.initTraceContext();
                }
                runnable.run();
            } finally {
                // 清理追踪上下文
                HighPerformanceTraceContext.clearTraceContext();
            }
        };
    }
    
    /**
     * 包装Callable以传播追踪上下文
     */
    public static <T> Callable<T> wrap(Callable<T> callable) {
        // 捕获当前线程的追踪上下文
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        return () -> {
            try {
                // 在新线程中恢复追踪上下文
                if (traceId != null && spanId != null) {
                    HighPerformanceTraceContext.initTraceContext();
                }
                return callable.call();
            } finally {
                // 清理追踪上下文
                HighPerformanceTraceContext.clearTraceContext();
            }
        };
    }
    
    /**
     * 包装Supplier以传播追踪上下文
     */
    public static <T> Supplier<T> wrap(Supplier<T> supplier) {
        // 捕获当前线程的追踪上下文
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        return () -> {
            try {
                // 在新线程中恢复追踪上下文
                if (traceId != null && spanId != null) {
                    HighPerformanceTraceContext.initTraceContext();
                }
                return supplier.get();
            } finally {
                // 清理追踪上下文
                HighPerformanceTraceContext.clearTraceContext();
            }
        };
    }
    
    /**
     * 创建带追踪上下文传播的CompletableFuture
     */
    public static <T> CompletableFuture<T> supplyAsync(Supplier<T> supplier) {
        Supplier<T> wrappedSupplier = wrap(supplier);
        return CompletableFuture.supplyAsync(wrappedSupplier);
    }
    
    /**
     * 创建带追踪上下文传播的CompletableFuture（指定执行器）
     */
    public static <T> CompletableFuture<T> supplyAsync(Supplier<T> supplier, Executor executor) {
        Supplier<T> wrappedSupplier = wrap(supplier);
        return CompletableFuture.supplyAsync(wrappedSupplier, executor);
    }
    
    /**
     * 创建带追踪上下文传播的CompletableFuture（Runnable版本）
     */
    public static CompletableFuture<Void> runAsync(Runnable runnable) {
        Runnable wrappedRunnable = wrap(runnable);
        return CompletableFuture.runAsync(wrappedRunnable);
    }
    
    /**
     * 创建带追踪上下文传播的CompletableFuture（Runnable版本，指定执行器）
     */
    public static CompletableFuture<Void> runAsync(Runnable runnable, Executor executor) {
        Runnable wrappedRunnable = wrap(runnable);
        return CompletableFuture.runAsync(wrappedRunnable, executor);
    }
}