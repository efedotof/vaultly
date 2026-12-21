package com.efedotov.vaultly.dto.user;

public record UpdateRecoveryKeysRequest(
        String currentPassword,
        String recoveryPublicKey,
        String recoveryEncryptedRsaKey) {

    public UpdateRecoveryKeysRequest {
        if (currentPassword == null || currentPassword.isBlank()) {
            throw new IllegalArgumentException("currentPassword не может быть пустым");
        }
        if (recoveryPublicKey == null || recoveryPublicKey.isBlank()) {
            throw new IllegalArgumentException("recoveryPublicKey не может быть пустым");
        }
        if (recoveryEncryptedRsaKey == null || recoveryEncryptedRsaKey.isBlank()) {
            throw new IllegalArgumentException("recoveryEncryptedRsaKey не может быть пустым");
        }
        currentPassword = currentPassword.trim();
        recoveryPublicKey = recoveryPublicKey.trim();
        recoveryEncryptedRsaKey = recoveryEncryptedRsaKey.trim();
    }
}