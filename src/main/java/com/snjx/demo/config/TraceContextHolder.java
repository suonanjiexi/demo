package com.snjx.demo.config;

/**
 * 追踪上下文持有者
 */
public class TraceContextHolder {
    
    private static final ThreadLocal<TraceContext> CONTEXT_HOLDER = new ThreadLocal<>();
    
    /**
     * 设置追踪上下文
     */
    public static void setContext(TraceContext context) {
        CONTEXT_HOLDER.set(context);
    }
    
    /**
     * 获取追踪上下文
     */
    public static TraceContext getContext() {
        return CONTEXT_HOLDER.get();
    }
    
    /**
     * 清理追踪上下文
     */
    public static void clearContext() {
        CONTEXT_HOLDER.remove();
    }
    
    /**
     * 检查是否存在追踪上下文
     */
    public static boolean hasContext() {
        return CONTEXT_HOLDER.get() != null;
    }
    
    /**
     * 获取当前追踪ID
     */
    public static String getTraceId() {
        TraceContext context = CONTEXT_HOLDER.get();
        return context != null ? context.getTraceId() : null;
    }
    
    /**
     * 获取当前跨度ID
     */
    public static String getSpanId() {
        TraceContext context = CONTEXT_HOLDER.get();
        return context != null ? context.getSpanId() : null;
    }
}