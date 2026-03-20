package com.example.sprint_redbus_application.exception;

public class InsufficientResourceException extends RuntimeException{
    public InsufficientResourceException(String msg){
        super(msg);
    }
}
