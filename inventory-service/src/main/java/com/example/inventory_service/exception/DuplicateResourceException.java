package com.example.inventory_service.exception;

public class DuplicateResourceException extends RuntimeException {

	private static final long serialVersionUID = 1L;
    public DuplicateResourceException(String message) {
        super(message);
    }
}