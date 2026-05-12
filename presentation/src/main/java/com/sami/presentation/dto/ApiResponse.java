package com.sami.presentation.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> {
    private int code;
    private String message;
    private String traceId;
    private T data;
    private LocalDateTime timestamp;

    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .code(200)
                .message("Success")
                .traceId(org.slf4j.MDC.get(com.sami.presentation.config.TraceIdFilter.MDC_TRACE_ID_KEY))
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }

    public static <T> ApiResponse<T> created(T data) {
        return ApiResponse.<T>builder()
                .code(201)
                .message("Created")
                .traceId(org.slf4j.MDC.get(com.sami.presentation.config.TraceIdFilter.MDC_TRACE_ID_KEY))
                .data(data)
                .timestamp(LocalDateTime.now())
                .build();
    }
}
