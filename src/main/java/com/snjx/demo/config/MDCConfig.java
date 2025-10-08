package com.snjx.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Slf4j
@Configuration
public class MDCConfig implements WebFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        // 生成唯一的跟踪ID
        String traceId = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
        String spanId = UUID.randomUUID().toString().replace("-", "").substring(0, 16);
        
        // 将跟踪信息放入MDC
        MDC.put("traceId", traceId);
        MDC.put("spanId", spanId);
        
        // 记录请求开始
        log.info("Start processing request: {} {}", 
                exchange.getRequest().getMethod(), 
                exchange.getRequest().getURI());
        
        return chain.filter(exchange)
                .doFinally(signalType -> {
                    // 记录请求结束
                    log.info("Finish processing request: {} {}", 
                            exchange.getRequest().getMethod(), 
                            exchange.getRequest().getURI());
                    // 清理MDC
                    MDC.clear();
                });
    }
}