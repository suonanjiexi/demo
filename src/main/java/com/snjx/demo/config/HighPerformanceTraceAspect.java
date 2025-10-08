package com.snjx.demo.config;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

/**
 * 高性能链路追踪切面
 */
@Aspect
@Component
public class HighPerformanceTraceAspect {
    
    @Autowired
    private TraceAnnotationProcessor annotationProcessor;
    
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
        
        // 处理@Traceable注解
        String operationName = annotationProcessor.processTraceableAnnotation(method, target);
        
        // 使用高性能追踪模板执行方法
        return HighPerformanceTraceTemplate.execute(operationName, () -> {
            try {
                return joinPoint.proceed();
            } catch (RuntimeException e) {
                throw e;
            } catch (Throwable t) {
                throw new RuntimeException(t);
            }
        });
    }
}