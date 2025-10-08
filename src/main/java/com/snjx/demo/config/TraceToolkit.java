package com.snjx.demo.config;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Supplier;

/**
 * 链路追踪工具包
 */
public class TraceToolkit {
    
    /**
     * 创建带追踪的CompletableFuture
     */
    public static <T> CompletableFuture<T> supplyAsync(Supplier<T> supplier) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                HighPerformanceTraceContext.initTraceContext();
                return supplier.get();
            } finally {
                HighPerformanceTraceContext.clearTraceContext();
            }
        });
    }
    
    /**
     * 创建带追踪的CompletableFuture（指定执行器）
     */
    public static <T> CompletableFuture<T> supplyAsync(Supplier<T> supplier, Executor executor) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                HighPerformanceTraceContext.initTraceContext();
                return supplier.get();
            } finally {
                HighPerformanceTraceContext.clearTraceContext();
            }
        }, executor);
    }
    
    /**
     * 在当前线程中执行带追踪的操作
     */
    public static <T> T executeInTraceContext(Supplier<T> supplier) {
        try {
            HighPerformanceTraceContext.initTraceContext();
            return supplier.get();
        } finally {
            HighPerformanceTraceContext.clearTraceContext();
        }
    }
    
    /**
     * 在当前线程中执行带追踪的操作（无返回值）
     */
    public static void executeInTraceContext(Runnable runnable) {
        try {
            HighPerformanceTraceContext.initTraceContext();
            runnable.run();
        } finally {
            HighPerformanceTraceContext.clearTraceContext();
        }
    }
}