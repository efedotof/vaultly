package com.efedotov.vaultly.dto.user;

public record UpdateKeysRequest(String publicKey, String currentPassword) {

    public UpdateKeysRequest {
        if (publicKey == null || publicKey.isBlank()) {
            throw new IllegalArgumentException("publicKey не может быть пустым");
        }
        if (currentPassword == null || currentPassword.isBlank()) {
            throw new IllegalArgumentException("currentPassword не может быть пустым");
        }
        publicKey = publicKey.trim();
        currentPassword = currentPassword.trim();
    }
}