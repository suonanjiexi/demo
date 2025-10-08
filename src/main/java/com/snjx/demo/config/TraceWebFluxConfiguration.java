package com.snjx.demo.config;

import org.springframework.context.annotation.Configuration;

/**
 * 追踪WebFlux配置类
 */
@Configuration
public class TraceWebFluxConfiguration {
    
    // WebFlux相关的追踪配置
    // 由于TraceWebFluxHandler已经是一个@Component，Spring会自动注册它
}