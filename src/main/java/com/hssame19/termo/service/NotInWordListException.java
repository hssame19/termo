package com.hssame19.termo.service;

public class NotInWordListException extends RuntimeException {
    public NotInWordListException(String message) {
        super(message);
    }
}
