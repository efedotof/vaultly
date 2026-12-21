package com.efedotov.vaultly.dto.auth;

public record LogoutRequest(String token) {
    public LogoutRequest {
        if (token == null || token.isBlank())
            throw new IllegalArgumentException("token не может быть пустым");

        token = token.trim();
    }
}