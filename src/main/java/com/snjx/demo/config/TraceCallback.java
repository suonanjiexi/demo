package com.snjx.demo.config;

/**
 * 追踪操作回调接口
 */
public interface TraceCallback<T> {
    
    /**
     * 追踪操作开始前回调
     * @param span 追踪跨度
     */
    default void onStart(LightweightSpan span) {
        // 默认空实现
    }
    
    /**
     * 追踪操作成功完成后回调
     * @param span 追踪跨度
     * @param result 操作结果
     */
    default void onSuccess(LightweightSpan span, T result) {
        // 默认空实现
    }
    
    /**
     * 追踪操作发生异常时回调
     * @param span 追踪跨度
     * @param throwable 异常
     */
    default void onError(LightweightSpan span, Throwable throwable) {
        // 默认空实现
    }
    
    /**
     * 追踪操作完成后回调（无论成功或失败）
     * @param span 追踪跨度
     */
    default void onComplete(LightweightSpan span) {
        // 默认空实现
    }
}