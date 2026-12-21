package com.efedotov.vaultly.dto.auth;

public record TokenValidationRequest(String token) {
    public TokenValidationRequest {
        if (token == null || token.isBlank())
            throw new IllegalArgumentException("token не может быть пустым");
        token = token.trim();
    }
}
