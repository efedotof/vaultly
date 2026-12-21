package com.efedotov.vaultly.dto.auth;

public record TotpDisableRequest(String code) {
    public TotpDisableRequest {
        if (code == null || code.isBlank())
            throw new IllegalArgumentException("code не может быть пустым");
        code = code.trim();
    }
}