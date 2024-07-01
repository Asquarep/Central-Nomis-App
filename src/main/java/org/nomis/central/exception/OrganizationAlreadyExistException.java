package org.nomis.central.exception;

public class OrganizationAlreadyExistException extends RuntimeException {
    public OrganizationAlreadyExistException(String  message) {
        super(message);
    }
}
