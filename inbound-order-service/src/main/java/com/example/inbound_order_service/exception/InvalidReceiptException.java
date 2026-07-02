package com.example.inbound_order_service.exception;

public class InvalidReceiptException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public InvalidReceiptException(String message) {
        super(message);
    }

}