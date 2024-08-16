package org.nomis.central.exception;

public class CentralSyncException extends RuntimeException {
    public CentralSyncException(String message) {
        super(message);
    }
}
