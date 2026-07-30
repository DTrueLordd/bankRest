package com.example.bankcards.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleNotFound(ResourceNotFoundException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                Map.of("message", e.getMessage())
        );
    }

    @ExceptionHandler(InstanceAlreadyExistsException.class)
    public ResponseEntity<?> handleAlreadyExists(InstanceAlreadyExistsException e){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                Map.of("message", e.getMessage())
        );
    }

    @ExceptionHandler(InsufficientFundsException.class)
    public ResponseEntity<?> handleInsufficientFunds(InsufficientFundsException e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                Map.of("message", e.getMessage())
        );
    }

    @ExceptionHandler(BlockedCardException.class)
    public ResponseEntity<?> handleBlockedCard(BlockedCardException e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of( "message", e.getMessage()));
    }
}
