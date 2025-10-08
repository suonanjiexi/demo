package com.snjx.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

@Slf4j
@Configuration
public class MDCConfig implements WebFilter {
    
    @Autowired
    private TraceSampler traceSampler;

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        // 初始化高性能追踪上下文
        HighPerformanceTraceContext.initTraceContext();
        
        // 获取追踪信息
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        // 检查是否应该采样当前请求
        if (!traceSampler.shouldSample(traceId)) {
            // 如果不采样，直接继续处理请求
            return chain.filter(exchange);
        }
        
        // 将追踪信息放入MDC以便日志输出
        MDC.put("traceId", traceId);
        MDC.put("spanId", spanId);
        
        // 记录请求开始
        String requestMethod = exchange.getRequest().getMethod().name();
        String requestPath = exchange.getRequest().getPath().value();
        String clientIP = getClientIP(exchange);
        
        HighPerformanceTraceLogger.info(null, "Start processing request: " + requestMethod + " " + requestPath + " from " + clientIP);
        
        // 记录请求头信息
        exchange.getRequest().getHeaders().forEach((name, values) -> {
            if (!name.toLowerCase().contains("authorization")) { // 避免记录敏感信息
                HighPerformanceTraceLogger.debug(null, "Request Header - " + name + ": " + values);
            }
        });
        
        return chain.filter(exchange)
                .doOnSuccess(aVoid -> {
                    // 记录请求结束 - 成功
                    int statusCode = exchange.getResponse().getStatusCode() != null ? 
                            exchange.getResponse().getStatusCode().value() : 0;
                    HighPerformanceTraceLogger.info(null, "Finish processing request: " + requestMethod + " " + requestPath + " with status " + statusCode);
                })
                .doOnError(throwable -> {
                    // 记录请求结束 - 异常
                    HighPerformanceTraceLogger.error(null, "Error processing request: " + requestMethod + " " + requestPath + " - " + throwable.getMessage(), throwable);
                })
                .doFinally(signalType -> {
                    // 清理追踪上下文
                    HighPerformanceTraceContext.clearTraceContext();
                    MDC.clear();
                });
    }
    
    /**
     * 获取客户端IP地址
     */
    private String getClientIP(ServerWebExchange exchange) {
        String xForwardedFor = exchange.getRequest().getHeaders().getFirst("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        
        String xRealIP = exchange.getRequest().getHeaders().getFirst("X-Real-IP");
        if (xRealIP != null && !xRealIP.isEmpty()) {
            return xRealIP;
        }
        
        return exchange.getRequest().getRemoteAddress() != null ? 
                exchange.getRequest().getRemoteAddress().getHostString() : "unknown";
    }
}