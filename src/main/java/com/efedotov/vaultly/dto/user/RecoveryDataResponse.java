package com.efedotov.vaultly.dto.user;

import java.util.Objects;

public record RecoveryDataResponse(String encryptedRsaKey) {

    public RecoveryDataResponse {
        Objects.requireNonNull(encryptedRsaKey, "encryptedRsaKey не может быть пустым");
        if (encryptedRsaKey.isBlank()) {
            throw new IllegalArgumentException("encryptedRsaKey не может быть пустым");
        }
    }
}