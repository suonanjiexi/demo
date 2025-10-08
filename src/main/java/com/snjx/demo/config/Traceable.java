package com.snjx.demo.config;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * 自定义注解，用于标记需要追踪的方法
 */
@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Traceable {
    /**
     * 操作名称
     */
    String value() default "";
    
    /**
     * 采样率 (0.0-1.0, -1表示使用全局配置)
     */
    double samplingRate() default -1.0;
    
    /**
     * 是否记录方法参数
     */
    boolean logParameters() default true;
    
    /**
     * 是否记录返回值
     */
    boolean logReturnValue() default true;
    
    /**
     * 是否启用性能监控
     */
    boolean performanceMonitoring() default true;
}