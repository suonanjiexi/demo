package com.snjx.demo.config;

import ch.qos.logback.classic.pattern.ClassicConverter;
import ch.qos.logback.classic.spi.ILoggingEvent;
import org.slf4j.MDC;

public class SpanIdConverter extends ClassicConverter {
    @Override
    public String convert(ILoggingEvent event) {
        String spanId = MDC.get("spanId");
        return spanId != null ? spanId : "N/A";
    }
}