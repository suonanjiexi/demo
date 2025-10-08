package com.snjx.demo.exception;

import com.snjx.demo.config.ExceptionTraceLogger;
import com.snjx.demo.dto.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.bind.support.WebExchangeBindException;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @Autowired
    private ExceptionTraceLogger exceptionTraceLogger;

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiResponse<Void>> handleUserNotFoundException(UserNotFoundException ex) {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        log.warn("[{}] [{}] User not found: {}", traceId, spanId, ex.getMessage());
        exceptionTraceLogger.logException(ex, "handle-user-not-found");
        
        ApiResponse<Void> response = ApiResponse.error(404, ex.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(WebExchangeBindException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleValidationException(WebExchangeBindException ex) {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        log.warn("[{}] [{}] Validation failed: {}", traceId, spanId, ex.getMessage());
        exceptionTraceLogger.logException(ex, "handle-validation-error");
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        ApiResponse<Map<String, String>> response = ApiResponse.error(400, "参数验证失败");
        response.setData(errors);
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(BindException.class)
    public ResponseEntity<ApiResponse<Map<String, String>>> handleBindException(BindException ex) {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        log.warn("[{}] [{}] Bind failed: {}", traceId, spanId, ex.getMessage());
        exceptionTraceLogger.logException(ex, "handle-bind-error");
        
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.put(fieldName, errorMessage);
        });
        ApiResponse<Map<String, String>> response = ApiResponse.error(400, "参数绑定失败");
        response.setData(errors);
        return ResponseEntity.badRequest().body(response);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGenericException(Exception ex) {
        String traceId = MDC.get("traceId");
        String spanId = MDC.get("spanId");
        
        log.error("[{}] [{}] Unexpected error occurred", traceId, spanId, ex);
        exceptionTraceLogger.logException(ex, "handle-generic-error");
        
        ApiResponse<Void> response = ApiResponse.error(500, "系统内部错误");
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }
}