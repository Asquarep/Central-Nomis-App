package org.nomis.central.utils;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UUIDGenerator {
    public static String generateRandomUUID() {
        return UUID.randomUUID().toString();
    }
}
