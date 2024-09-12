package org.nomis.central.exception;

import org.apache.commons.lang3.StringUtils;

import java.util.Map;

public class IllegalTypeException extends RuntimeException {

    public IllegalTypeException(String  message) {
        super(message);
    }

    private static String generateMessage(String entity, Map<String, String> searchParams) {
        return StringUtils.capitalize(entity) +
                " Type Illegal " + searchParams;
    }
}
