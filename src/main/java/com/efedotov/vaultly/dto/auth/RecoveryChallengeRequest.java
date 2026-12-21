package com.efedotov.vaultly.dto.auth;

public record RecoveryChallengeRequest(String publicKey) {

    public RecoveryChallengeRequest {
        if (publicKey == null || publicKey.isBlank())
            throw new IllegalArgumentException("publicKey не может быть пустым");
        publicKey = publicKey.trim();
    }
}