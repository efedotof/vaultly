package com.efedotov.vaultly.dto.auth;

public record LoginWithTotpRequest(String preAuthToken,
        String totpCode) {

    public LoginWithTotpRequest {
        if (preAuthToken == null || preAuthToken.isBlank())
            throw new IllegalArgumentException("preAuthToken не может быть пустым");
        if (totpCode == null || totpCode.isBlank())
            throw new IllegalArgumentException("totpCode не может быть пустым");

        preAuthToken = preAuthToken.trim();
        totpCode = totpCode.trim();

    }

}