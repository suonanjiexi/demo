package com.snjx.demo.config;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

/**
 * 追踪上下文序列化器
 */
public class TraceContextSerializer {
    
    /**
     * 序列化追踪上下文为字符串
     */
    public static String serialize() {
        String traceId = HighPerformanceTraceContext.getTraceId();
        String spanId = HighPerformanceTraceContext.getSpanId();
        
        if (traceId == null || spanId == null) {
            return null;
        }
        
        Map<String, String> contextMap = new HashMap<>();
        contextMap.put("traceId", traceId);
        contextMap.put("spanId", spanId);
        
        // 将Map转换为JSON字符串（简化实现）
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        boolean first = true;
        for (Map.Entry<String, String> entry : contextMap.entrySet()) {
            if (!first) {
                sb.append(",");
            }
            sb.append("\"").append(entry.getKey()).append("\":\"").append(entry.getValue()).append("\"");
            first = false;
        }
        sb.append("}");
        
        // 使用Base64编码
        return Base64.getEncoder().encodeToString(sb.toString().getBytes());
    }
    
    /**
     * 从字符串反序列化追踪上下文
     */
    public static void deserialize(String serializedContext) {
        if (serializedContext == null || serializedContext.isEmpty()) {
            return;
        }
        
        try {
            // Base64解码
            byte[] decodedBytes = Base64.getDecoder().decode(serializedContext);
            String json = new String(decodedBytes);
            
            // 简化的JSON解析（实际项目中应使用JSON库）
            // 格式: {"traceId":"xxx","spanId":"yyy"}
            String traceId = extractValue(json, "traceId");
            String spanId = extractValue(json, "spanId");
            
            if (traceId != null && spanId != null) {
                // 初始化追踪上下文
                HighPerformanceTraceContext.initTraceContext();
            }
        } catch (Exception e) {
            HighPerformanceTraceLogger.error(null, "Failed to deserialize trace context", e);
        }
    }
    
    /**
     * 从JSON字符串中提取值
     */
    private static String extractValue(String json, String key) {
        String searchKey = "\"" + key + "\":\"";
        int startIndex = json.indexOf(searchKey);
        if (startIndex == -1) {
            return null;
        }
        
        startIndex += searchKey.length();
        int endIndex = json.indexOf("\"", startIndex);
        if (endIndex == -1) {
            return null;
        }
        
        return json.substring(startIndex, endIndex);
    }
    
    /**
     * 将追踪上下文注入到HTTP头中
     */
    public static void injectToHeaders(Map<String, String> headers) {
        String serializedContext = serialize();
        if (serializedContext != null) {
            headers.put("X-Trace-Context", serializedContext);
        }
    }
    
    /**
     * 从HTTP头中提取追踪上下文
     */
    public static void extractFromHeaders(Map<String, String> headers) {
        String serializedContext = headers.get("X-Trace-Context");
        if (serializedContext != null) {
            deserialize(serializedContext);
        }
    }
}