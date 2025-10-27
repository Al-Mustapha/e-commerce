package com.example.e_commerce.ErrorHandler;


public class InsufficientStockException extends RuntimeException{
    public InsufficientStockException(String message) {
        super(message);
    }
}
