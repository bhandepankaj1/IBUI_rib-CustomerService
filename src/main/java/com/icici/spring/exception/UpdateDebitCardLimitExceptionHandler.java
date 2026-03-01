package com.icici.spring.exception;

import java.util.stream.Collectors;

import com.icici.spring.controller.BankAccountCustomerServiceController;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice(assignableTypes = BankAccountCustomerServiceController.class)
public class UpdateDebitCardLimitExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(UpdateDebitCardLimitExceptionHandler.class);

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgumentException(
            IllegalArgumentException ex, WebRequest request) {

        String uri = extractUri(request);
        log.warn("[UPDATE DEBIT CARD LIMIT EXCEPTION] IllegalArgumentException at {}: {}", uri, ex.getMessage());
        return buildErrorResponse(ex, HttpStatus.BAD_REQUEST, "400");
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, WebRequest request) {

        String uri = extractUri(request);
        String fieldErrors = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> fe.getField() + ": " + fe.getDefaultMessage())
                .collect(Collectors.joining("; "));

        log.warn("[UPDATE DEBIT CARD LIMIT EXCEPTION] Validation failed at {}: {}", uri, fieldErrors);

        ErrorResponse error = new ErrorResponse();
        error.setCode("400");
        error.setMessage("Validation failed: " + fieldErrors);
        error.setStatus(HttpStatus.BAD_REQUEST.value());
        error.setTimestamp(System.currentTimeMillis());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler({RuntimeException.class, Exception.class})
    public ResponseEntity<ErrorResponse> handleAllExceptions(Exception ex, WebRequest request) {

        String uri = extractUri(request);
        log.error("[UPDATE DEBIT CARD LIMIT EXCEPTION] Unexpected error at {}: {}", uri, ex.getMessage(), ex);
        return buildErrorResponse(ex, HttpStatus.INTERNAL_SERVER_ERROR, "500");
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(
            Exception ex, HttpStatus status, String errorCode) {

        ErrorResponse error = new ErrorResponse();
        error.setCode(errorCode);
        error.setMessage(ex.getMessage());
        error.setStatus(status.value());
        error.setTimestamp(System.currentTimeMillis());

        return ResponseEntity.status(status).body(error);
    }

    private String extractUri(WebRequest request) {
        if (request instanceof ServletWebRequest) {
            return ((ServletWebRequest) request).getRequest().getRequestURI();
        }
        return request.getDescription(false);
    }

    public static class ErrorResponse {
        private String code;
        private String message;
        private int status;
        private long timestamp;

        public String getCode() { return code; }
        public void setCode(String code) { this.code = code; }

        public String getMessage() { return message; }
        public void setMessage(String message) { this.message = message; }

        public int getStatus() { return status; }
        public void setStatus(int status) { this.status = status; }

        public long getTimestamp() { return timestamp; }
        public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
    }
}
