package com.snjx.demo.config;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.PrintWriter;
import java.io.StringWriter;

@Component
@Slf4j
public class ExceptionTraceLogger {

    /**
     * 记录异常堆栈信息
     */
    public void logException(Exception ex, String operation) {
        // 获取完整的堆栈跟踪
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        ex.printStackTrace(pw);
        String stackTrace = sw.toString();
        
        // 记录异常信息和堆栈跟踪
        TraceUtils.error("Exception occurred in operation '" + operation + "': " + ex.getMessage() + "\nStack Trace:\n" + stackTrace, ex);
    }
    
    /**
     * 记录自定义错误信息
     */
    public void logError(String message, String operation) {
        TraceUtils.error("Error in operation '" + operation + "': " + message);
    }
    
    /**
     * 记录警告信息
     */
    public void logWarning(String message, String operation) {
        TraceUtils.warn("Warning in operation '" + operation + "': " + message);
    }
}