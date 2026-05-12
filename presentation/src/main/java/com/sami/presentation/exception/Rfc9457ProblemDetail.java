package com.sami.presentation.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.slf4j.MDC;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Rfc9457ProblemDetail extends ProblemDetail {

    private final LocalDateTime timestamp = LocalDateTime.now();
    private final String traceId;
    private List<ValidationError> errors;

    private Rfc9457ProblemDetail(int status, String detail) {
        super(status);
        this.setDetail(detail);
        this.traceId = MDC.get(com.sami.presentation.config.TraceIdFilter.MDC_TRACE_ID_KEY);
    }

    public static Rfc9457ProblemDetail forStatusAndDetail(HttpStatus status, String detail) {
        return new Rfc9457ProblemDetail(status.value(), detail);
    }

    public void setErrors(List<ValidationError> errors) {
        this.errors = errors;
    }

    public record ValidationError(String field, String message) {}
}
