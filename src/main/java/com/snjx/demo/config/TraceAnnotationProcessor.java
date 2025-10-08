package com.snjx.demo.config;

import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

/**
 * 链路追踪注解处理器
 */
@Component
public class TraceAnnotationProcessor {
    
    /**
     * 处理@Traceable注解
     */
    public String processTraceableAnnotation(Method method, Object target) {
        Traceable traceable = method.getAnnotation(Traceable.class);
        if (traceable != null) {
            // 如果有自定义的操作名称，使用它
            if (!traceable.value().isEmpty()) {
                return traceable.value();
            }
            // 否则使用类名+方法名
            return target.getClass().getSimpleName() + "." + method.getName();
        }
        // 如果没有@Traceable注解，使用默认名称
        return target.getClass().getSimpleName() + "." + method.getName();
    }
    
    /**
     * 检查方法是否带有@Traceable注解
     */
    public boolean isTraceable(Method method) {
        return method.isAnnotationPresent(Traceable.class);
    }
    
    /**
     * 获取@Traceable注解的配置
     */
    public Traceable getTraceableAnnotation(Method method) {
        return method.getAnnotation(Traceable.class);
    }
    
    /**
     * 检查是否应该追踪方法
     */
    public boolean shouldTrace(Method method, Object target) {
        // 如果方法带有@Traceable注解，则追踪
        if (isTraceable(method)) {
            return true;
        }
        
        // 检查类是否带有@Traceable注解
        Traceable classTraceable = target.getClass().getAnnotation(Traceable.class);
        if (classTraceable != null) {
            return true;
        }
        
        return false;
    }
    
    /**
     * 获取操作名称
     */
    public String getOperationName(Method method, Object target) {
        // 检查方法上的注解
        Traceable methodTraceable = getTraceableAnnotation(method);
        if (methodTraceable != null && !methodTraceable.value().isEmpty()) {
            return methodTraceable.value();
        }
        
        // 检查类上的注解
        Traceable classTraceable = target.getClass().getAnnotation(Traceable.class);
        if (classTraceable != null && !classTraceable.value().isEmpty()) {
            return classTraceable.value() + "." + method.getName();
        }
        
        // 默认名称
        return target.getClass().getSimpleName() + "." + method.getName();
    }
    
    /**
     * 获取采样率配置
     */
    public double getSamplingRate(Method method, Object target) {
        // 检查方法上的注解
        Traceable methodTraceable = getTraceableAnnotation(method);
        if (methodTraceable != null && methodTraceable.samplingRate() >= 0) {
            return methodTraceable.samplingRate();
        }
        
        // 检查类上的注解
        Traceable classTraceable = target.getClass().getAnnotation(Traceable.class);
        if (classTraceable != null && classTraceable.samplingRate() >= 0) {
            return classTraceable.samplingRate();
        }
        
        // 返回默认采样率
        return TraceManager.getInstance().getConfiguration().getSamplingRate();
    }
    
    /**
     * 是否记录方法参数
     */
    public boolean shouldLogParameters(Method method, Object target) {
        // 检查方法上的注解
        Traceable methodTraceable = getTraceableAnnotation(method);
        if (methodTraceable != null) {
            return methodTraceable.logParameters();
        }
        
        // 检查类上的注解
        Traceable classTraceable = target.getClass().getAnnotation(Traceable.class);
        if (classTraceable != null) {
            return classTraceable.logParameters();
        }
        
        // 返回默认配置
        return TraceManager.getInstance().getConfiguration().isSqlTracingEnabled();
    }
    
    /**
     * 是否记录返回值
     */
    public boolean shouldLogReturnValue(Method method, Object target) {
        // 检查方法上的注解
        Traceable methodTraceable = getTraceableAnnotation(method);
        if (methodTraceable != null) {
            return methodTraceable.logReturnValue();
        }
        
        // 检查类上的注解
        Traceable classTraceable = target.getClass().getAnnotation(Traceable.class);
        if (classTraceable != null) {
            return classTraceable.logReturnValue();
        }
        
        // 返回默认配置
        return TraceManager.getInstance().getConfiguration().isSqlTracingEnabled();
    }
    
    /**
     * 是否启用性能监控
     */
    public boolean isPerformanceMonitoringEnabled(Method method, Object target) {
        // 检查方法上的注解
        Traceable methodTraceable = getTraceableAnnotation(method);
        if (methodTraceable != null) {
            return methodTraceable.performanceMonitoring();
        }
        
        // 检查类上的注解
        Traceable classTraceable = target.getClass().getAnnotation(Traceable.class);
        if (classTraceable != null) {
            return classTraceable.performanceMonitoring();
        }
        
        // 返回默认配置
        return TraceManager.getInstance().getConfiguration().isSqlTracingEnabled();
    }
}