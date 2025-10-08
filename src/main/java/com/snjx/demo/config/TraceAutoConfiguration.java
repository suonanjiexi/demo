package com.snjx.demo.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 追踪框架自动配置类
 */
@Configuration
@ConditionalOnProperty(name = "trace.enabled", havingValue = "true", matchIfMissing = true)
public class TraceAutoConfiguration {
    
    @Bean
    @ConfigurationProperties(prefix = "trace")
    public TraceConfiguration traceConfiguration() {
        return new TraceConfiguration();
    }
    
    @Bean
    @ConditionalOnMissingBean
    public TraceManager traceManager(TraceConfiguration traceConfiguration) {
        TraceManager traceManager = TraceManager.getInstance();
        traceManager.initialize(traceConfiguration);
        return traceManager;
    }
    
    @Bean
    @ConditionalOnMissingBean
    public TraceContextPropagator traceContextPropagator() {
        return new TraceContextPropagator();
    }
    
    @Bean
    @ConditionalOnMissingBean
    public TraceContextSerializer traceContextSerializer() {
        return new TraceContextSerializer();
    }
    
    @Bean
    @ConditionalOnMissingBean
    public TraceUtils traceUtils() {
        return new TraceUtils();
    }
}