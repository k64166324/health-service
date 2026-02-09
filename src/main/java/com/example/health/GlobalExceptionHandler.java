package com.example.health;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.server.ResponseStatusException;

@ControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Handle exceptions which carry an HTTP status (e.g. ResponseStatusException).
     * Returns a JSON payload with `status` and `message` fields and preserves the status code.
     */
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErrorResponse> handleResponseStatus(ResponseStatusException ex) {
        String msg = ex.getReason() == null ? ex.getMessage() : ex.getReason();
        ErrorResponse body = new ErrorResponse("error", msg);
        return ResponseEntity.status(ex.getStatusCode()).body(body);
    }

    /**
     * Convert NullPointerException to a JSON error response.
     */
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<ErrorResponse> handleNullPointer(NullPointerException ex) {
        String msg = ex.getMessage() == null ? "Null reference encountered" : ex.getMessage();
        ErrorResponse body = new ErrorResponse("error", msg);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }

    /**
     * Fallback handler for all other exceptions.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception ex) {
        String msg = ex.getMessage() == null ? "Internal Server Error" : ex.getMessage();
        ErrorResponse body = new ErrorResponse("error", msg);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(body);
    }
}
