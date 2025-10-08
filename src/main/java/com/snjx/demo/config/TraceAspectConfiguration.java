package com.snjx.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

/**
 * 追踪切面配置类
 */
@Configuration
@EnableAspectJAutoProxy
public class TraceAspectConfiguration {
    
    // 启用AspectJ自动代理，支持追踪切面
}