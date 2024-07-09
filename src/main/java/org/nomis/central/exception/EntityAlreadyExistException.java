package org.nomis.central.exception;

public class EntityAlreadyExistException extends RuntimeException {
    public EntityAlreadyExistException(String  message) {
        super(message);
    }
}
