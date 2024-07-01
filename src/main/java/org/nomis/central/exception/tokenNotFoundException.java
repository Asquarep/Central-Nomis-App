package org.nomis.central.exception;

public class tokenNotFoundException extends RuntimeException{
    public tokenNotFoundException(String message) {
        super(message);
    }
}
