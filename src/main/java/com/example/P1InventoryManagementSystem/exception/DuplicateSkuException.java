package com.example.P1InventoryManagementSystem.exception;

public class DuplicateSkuException extends RuntimeException {
    public DuplicateSkuException(String message){
        super(message);
    }
}
