package com.anurag.util;

import java.util.UUID;

public final class IdGenerator {

    private IdGenerator() {
        // Prevent instantiation
    }

    public static String generateUuid() {
        return UUID.randomUUID().toString();
    }

    public static String generateCompactUuid() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
