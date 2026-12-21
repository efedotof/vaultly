package com.efedotov.vaultly.dto.auth;

public record TotpSetupResponse(
        String qrCodeUrl) {
    public TotpSetupResponse {
        if (qrCodeUrl == null || qrCodeUrl.isBlank())
            throw new IllegalArgumentException("qrCodeUrl не может быть пустым");

        qrCodeUrl = qrCodeUrl.trim();
    }
}