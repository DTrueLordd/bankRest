package com.example.bankcards.exception;

public class InstanceAlreadyExistsException extends RuntimeException {
    public InstanceAlreadyExistsException(String message) {
        super(message);
    }
}
