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
public class LoggingAspect {

    @Pointcut("execution(* com.snjx.demo.service.*.*(..))")
    public void serviceLayer() {}

    @Pointcut("execution(* com.snjx.demo.controller.*.*(..))")
    public void controllerLayer() {}

    @Pointcut("execution(* com.snjx.demo.repository.*.*(..))")
    public void repositoryLayer() {}

    @Around("serviceLayer() || controllerLayer() || repositoryLayer()")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String methodName = joinPoint.getSignature().getName();
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");

        log.info("[{}] [{}] Start executing {}.{}", traceId, spanId, className, methodName);

        Object result;
        try {
            result = joinPoint.proceed();
            long executionTime = System.currentTimeMillis() - start;
            log.info("[{}] [{}] Finished executing {}.{} in {} ms", traceId, spanId, className, methodName, executionTime);
            return result;
        } catch (Exception e) {
            long executionTime = System.currentTimeMillis() - start;
            log.error("[{}] [{}] Exception in {}.{} after {} ms: {}", traceId, spanId, className, methodName, executionTime, e.getMessage(), e);
            throw e;
        }
    }
}