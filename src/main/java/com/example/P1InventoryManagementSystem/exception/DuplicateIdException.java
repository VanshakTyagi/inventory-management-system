package com.example.P1InventoryManagementSystem.exception;

public class DuplicateIdException extends RuntimeException{
    public DuplicateIdException(String message){
        super(message);
    }
}
