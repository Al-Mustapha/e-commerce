package com.example.e_commerce.ErrorHandler;

public class NoCartAvailableException extends RuntimeException{
    public NoCartAvailableException(String message) {
        super(message);
    }
}
