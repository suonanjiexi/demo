package com.snjx.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.util.Arrays;

@Aspect
@Component
@Slf4j
public class EnhancedTraceAspect {

    @Autowired
    private TraceAnnotationProcessor traceAnnotationProcessor;

    // 定义切点，匹配所有带有@Traceable注解的方法
    @Pointcut("@annotation(com.snjx.demo.config.Traceable)")
    public void traceableMethods() {}

    // 定义切点，匹配所有控制器、服务和仓储层的方法
    @Pointcut("execution(* com.snjx.demo.controller..*(..)) || " +
              "execution(* com.snjx.demo.service..*(..)) || " +
              "execution(* com.snjx.demo.repository..*(..))")
    public void applicationLayerMethods() {}

    @Around("traceableMethods() || applicationLayerMethods()")
    public Object traceMethodExecution(ProceedingJoinPoint joinPoint) throws Throwable {
        // 获取方法签名
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        Object target = joinPoint.getTarget();
        
        // 获取操作名称
        String operationName = traceAnnotationProcessor.getOperationName(method, target);
        
        // 检查是否应该记录参数
        boolean logParameters = traceAnnotationProcessor.shouldLogParameters(method, target);
        
        // 记录方法开始
        if (logParameters) {
            log.info("Starting trace for operation: {} with args: {}", operationName, Arrays.toString(joinPoint.getArgs()));
        } else {
            log.info("Starting trace for operation: {}", operationName);
        }
        
        // 使用追踪模板执行方法
        SpanBuilder builder = SpanBuilder.create(operationName);
        LightweightSpan span = builder.build();
        
        try {
            Object result = joinPoint.proceed();
            
            // 检查是否应该记录返回值
            boolean logReturnValue = traceAnnotationProcessor.shouldLogReturnValue(method, target);
            if (logReturnValue) {
                log.info("Operation {} completed successfully with result: {}", operationName, result);
            } else {
                log.info("Operation {} completed successfully", operationName);
            }
            
            return result;
        } catch (Exception e) {
            log.error("Operation {} failed with exception: {}", operationName, e.getMessage(), e);
            span.logError("Operation failed", e);
            throw e;
        } finally {
            span.close();
        }
    }
}