package com.snjx.demo.config;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 追踪上下文栈，支持嵌套追踪
 */
public class TraceContextStack {
    
    private static final ThreadLocal<Deque<HighPerformanceTraceContext.TraceContextData>> CONTEXT_STACK = 
        ThreadLocal.withInitial(ArrayDeque::new);
    
    /**
     * 压入追踪上下文
     */
    public static void pushContext(HighPerformanceTraceContext.TraceContextData context) {
        CONTEXT_STACK.get().push(context);
    }
    
    /**
     * 弹出追踪上下文
     */
    public static HighPerformanceTraceContext.TraceContextData popContext() {
        Deque<HighPerformanceTraceContext.TraceContextData> stack = CONTEXT_STACK.get();
        return stack.isEmpty() ? null : stack.pop();
    }
    
    /**
     * 获取当前追踪上下文
     */
    public static HighPerformanceTraceContext.TraceContextData getCurrentContext() {
        Deque<HighPerformanceTraceContext.TraceContextData> stack = CONTEXT_STACK.get();
        return stack.isEmpty() ? null : stack.peek();
    }
    
    /**
     * 获取当前追踪ID
     */
    public static String getTraceId() {
        HighPerformanceTraceContext.TraceContextData context = getCurrentContext();
        return context != null ? context.getTraceId() : null;
    }
    
    /**
     * 获取当前跨度ID
     */
    public static String getSpanId() {
        HighPerformanceTraceContext.TraceContextData context = getCurrentContext();
        return context != null ? context.getSpanId() : null;
    }
    
    /**
     * 检查栈是否为空
     */
    public static boolean isEmpty() {
        return CONTEXT_STACK.get().isEmpty();
    }
    
    /**
     * 清理上下文栈
     */
    public static void clear() {
        CONTEXT_STACK.remove();
    }
}