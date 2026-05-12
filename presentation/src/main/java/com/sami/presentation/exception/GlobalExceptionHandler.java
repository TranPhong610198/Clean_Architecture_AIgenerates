package com.sami.presentation.exception;

import com.sami.application.exception.RoomNotFoundException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(RoomNotFoundException.class)
    public Rfc9457ProblemDetail handleRoomNotFoundException(RoomNotFoundException ex) {
        Rfc9457ProblemDetail problemDetail = Rfc9457ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
        problemDetail.setTitle("Room Not Found");
        problemDetail.setType(URI.create("https://api.sami.com/errors/not-found"));
        return problemDetail;
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public Rfc9457ProblemDetail handleIllegalArgumentException(IllegalArgumentException ex) {
        Rfc9457ProblemDetail problemDetail = Rfc9457ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        problemDetail.setTitle("Bad Request");
        problemDetail.setType(URI.create("https://api.sami.com/errors/bad-request"));
        return problemDetail;
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        Rfc9457ProblemDetail problemDetail = Rfc9457ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, "Validation failed");
        problemDetail.setTitle("Unprocessable Entity");
        problemDetail.setType(URI.create("https://api.sami.com/errors/validation"));

        List<Rfc9457ProblemDetail.ValidationError> validationErrors = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> new Rfc9457ProblemDetail.ValidationError(error.getField(), error.getDefaultMessage()))
                .toList();

        problemDetail.setErrors(validationErrors);
        return ResponseEntity.status(status).body(problemDetail);
    }
}
