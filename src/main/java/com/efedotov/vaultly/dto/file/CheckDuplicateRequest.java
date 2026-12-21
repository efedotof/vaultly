package com.efedotov.vaultly.dto.file;

import java.util.regex.Pattern;

public record CheckDuplicateRequest(String hash, boolean isPublic) {

    private static final Pattern HASH_PATTERN = Pattern.compile("\\A[a-fA-F0-9]{64}\\z");

    public CheckDuplicateRequest {
        if (hash == null || hash.isBlank()) {
            throw new IllegalArgumentException("hash не может быть пустым");
        }
        hash = hash.trim();
        if (!HASH_PATTERN.matcher(hash).matches()) {
            throw new IllegalArgumentException("hash должен быть SHA-256 в hex (64 символа)");
        }
    }
}