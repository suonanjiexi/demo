package com.snjx.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.executor.statement.StatementHandler;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.ParameterMapping;
import org.apache.ibatis.plugin.*;
import org.apache.ibatis.session.ResultHandler;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.sql.Statement;
import java.util.List;
import java.util.Properties;

@Intercepts({
        @Signature(type = StatementHandler.class, method = "query", args = {Statement.class, ResultHandler.class}),
        @Signature(type = StatementHandler.class, method = "update", args = {Statement.class}),
        @Signature(type = StatementHandler.class, method = "batch", args = {Statement.class})
})
@Component
@Slf4j
public class SqlLoggingInterceptor implements Interceptor {

    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        StatementHandler statementHandler = (StatementHandler) invocation.getTarget();
        BoundSql boundSql = statementHandler.getBoundSql();
        String sql = boundSql.getSql();
        
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        // 记录SQL执行开始
        long startTime = System.currentTimeMillis();
        log.info("[{}] [{}] Start executing SQL: {}", traceId, spanId, sql);
        
        // 记录参数
        if (boundSql.getParameterObject() != null) {
            List<ParameterMapping> parameterMappings = boundSql.getParameterMappings();
            if (parameterMappings != null) {
                StringBuilder params = new StringBuilder();
                for (ParameterMapping parameterMapping : parameterMappings) {
                    String propertyName = parameterMapping.getProperty();
                    Object value = statementHandler.getBoundSql().getParameterObject();
                    params.append(propertyName).append("=").append(value).append(", ");
                }
                if (params.length() > 2) {
                    params.setLength(params.length() - 2);
                }
                log.info("[{}] [{}] SQL Parameters: {}", traceId, spanId, params.toString());
            }
        }
        
        try {
            // 执行SQL
            Object result = invocation.proceed();
            
            // 记录SQL执行结束
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            log.info("[{}] [{}] Finished executing SQL in {} ms", traceId, spanId, executionTime);
            
            return result;
        } catch (Exception e) {
            long endTime = System.currentTimeMillis();
            long executionTime = endTime - startTime;
            log.error("[{}] [{}] Exception occurred while executing SQL after {} ms: {}", 
                     traceId, spanId, executionTime, e.getMessage(), e);
            throw e;
        }
    }

    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }

    @Override
    public void setProperties(Properties properties) {
        // 可以设置一些自定义属性
    }
}