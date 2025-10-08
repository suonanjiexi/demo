package com.snjx.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class DatabaseTraceAspect {

    @Pointcut("execution(* com.snjx.demo.repository.*.*(..))")
    public void repositoryLayer() {}

    @Around("repositoryLayer()")
    public Object traceDatabaseOperations(ProceedingJoinPoint joinPoint) throws Throwable {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        long start = System.currentTimeMillis();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();

        log.info("[{}] [{}] Start executing repository method {}.{}", traceId, spanId, className, methodName);

        Object result;
        try {
            result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - start;
            log.info("[{}] [{}] Finished executing repository method {}.{} in {} ms", traceId, spanId, className, methodName, executionTime);
            return result;
        } catch (Exception e) {
            long executionTime = System.currentTimeMillis() - start;
            log.error("[{}] [{}] Exception in repository method {}.{} after {} ms: {}", traceId, spanId, className, methodName, executionTime, e.getMessage(), e);
            throw e;
        }
    }
}