package com.nimblix.prointern.exception.handler;

import com.nimblix.prointern.util.UserResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class UserExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<UserResponse<String>> handleRuntimeException(RuntimeException ex) {
        return new ResponseEntity<>(
                new UserResponse<>(false, ex.getMessage(), null),
                HttpStatus.BAD_REQUEST
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<UserResponse<String>> handleException(Exception ex) {
        return new ResponseEntity<>(
                new UserResponse<>(false, "Internal server error: " + ex.getMessage(), null),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}

