package com.snjx.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.server.WebFilter;
import org.springframework.web.server.WebFilterChain;
import reactor.core.publisher.Mono;

/**
 * Web请求追踪过滤器
 */
@Component
public class TraceWebFilter implements WebFilter {
    
    @Autowired
    private TraceSampler traceSampler;
    
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, WebFilterChain chain) {
        // 初始化追踪上下文
        HighPerformanceTraceContext.initTraceContext();
        
        // 获取追踪ID
        String traceId = HighPerformanceTraceContext.getTraceId();
        
        // 检查是否应该采样当前请求
        if (!traceSampler.shouldSample(traceId)) {
            // 如果不采样，直接继续处理请求
            return chain.filter(exchange);
        }
        
        // 创建追踪范围
        SpanBuilder builder = SpanBuilder.create("http-request");
        LightweightSpan span = builder.build();
        TraceScope traceScope = new TraceScope(span);
        
        try {
            // 添加HTTP请求相关信息到追踪范围
            traceScope.withTag("http.method", exchange.getRequest().getMethod().name())
                     .withTag("http.url", exchange.getRequest().getURI().toString())
                     .withTag("http.client_ip", getClientIP(exchange));
            
            // 记录请求开始
            traceScope.logEvent("HTTP request started");
            
            return chain.filter(exchange)
                    .doOnSuccess(aVoid -> {
                        // 记录请求结束 - 成功
                        int statusCode = exchange.getResponse().getStatusCode() != null ? 
                                exchange.getResponse().getStatusCode().value() : 0;
                        traceScope.withTag("http.status_code", String.valueOf(statusCode));
                        traceScope.logEvent("HTTP request completed successfully");
                    })
                    .doOnError(throwable -> {
                        // 记录请求结束 - 异常
                        traceScope.logError("HTTP request failed", throwable);
                    });
        } finally {
            // 关闭追踪范围
            traceScope.close();
            // 清理追踪上下文
            HighPerformanceTraceContext.clearTraceContext();
        }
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