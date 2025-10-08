package com.snjx.demo.config;

import java.util.concurrent.Callable;

/**
 * 链路追踪上下文传播工具
 */
public class TraceContextPropagation {
    
    /**
     * 包装Runnable以传播追踪上下文
     */
    public static Runnable wrap(Runnable runnable) {
        // 捕获当前线程的追踪上下文
        HighPerformanceTraceContext.TraceContextData context = HighPerformanceTraceContext.getCurrentContext();
        
        return () -> {
            try {
                // 在新线程中恢复追踪上下文
                if (context != null) {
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
        HighPerformanceTraceContext.TraceContextData context = HighPerformanceTraceContext.getCurrentContext();
        
        return () -> {
            try {
                // 在新线程中恢复追踪上下文
                if (context != null) {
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
     * 在当前线程中执行任务并传播追踪上下文
     */
    public static <T> T executeWithPropagation(Callable<T> callable) throws Exception {
        // 捕获当前线程的追踪上下文
        HighPerformanceTraceContext.TraceContextData context = HighPerformanceTraceContext.getCurrentContext();
        
        try {
            // 在当前线程中恢复追踪上下文
            if (context != null) {
                HighPerformanceTraceContext.initTraceContext();
            }
            return callable.call();
        } finally {
            // 清理追踪上下文
            HighPerformanceTraceContext.clearTraceContext();
        }
    }
}