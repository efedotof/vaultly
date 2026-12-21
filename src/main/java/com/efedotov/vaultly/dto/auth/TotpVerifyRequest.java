package com.efedotov.vaultly.dto.auth;

public record TotpVerifyRequest(String code) {
    public TotpVerifyRequest {
        if (code == null || code.isBlank())
            throw new IllegalArgumentException("code не может быть пустым");
        code = code.trim();
    }
}