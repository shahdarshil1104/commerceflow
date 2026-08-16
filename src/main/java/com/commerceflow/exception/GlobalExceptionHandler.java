package com.commerceflow.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    ResponseEntity<?> notFound(ResourceNotFoundException ex) { return body(HttpStatus.NOT_FOUND, ex.getMessage()); }
    @ExceptionHandler(BusinessRuleException.class)
    ResponseEntity<?> business(BusinessRuleException ex) { return body(HttpStatus.BAD_REQUEST, ex.getMessage()); }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<?> validation(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream().findFirst()
                .map(e -> e.getField() + ": " + e.getDefaultMessage()).orElse("Validation failed");
        return body(HttpStatus.BAD_REQUEST, msg);
    }
    private ResponseEntity<Map<String,Object>> body(HttpStatus status, String message) {
        Map<String,Object> map = new LinkedHashMap<>();
        map.put("timestamp", Instant.now()); map.put("status", status.value()); map.put("error", status.getReasonPhrase()); map.put("message", message);
        return ResponseEntity.status(status).body(map);
    }
}
