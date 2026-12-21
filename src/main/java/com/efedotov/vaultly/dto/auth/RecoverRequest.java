package com.efedotov.vaultly.dto.auth;

public record RecoverRequest(
        String publicKey,
        String challenge,
        String signature) {

    public RecoverRequest {
        if (publicKey == null || publicKey.isBlank())
            throw new IllegalArgumentException("publicKey не может быть пустым");
        if (challenge == null || challenge.isBlank())
            throw new IllegalArgumentException("challenge не может быть пустым");
        if (signature == null || signature.isBlank())
            throw new IllegalArgumentException("signature не может быть пустым");
        publicKey = publicKey.trim();
        challenge = challenge.trim();
        signature = signature.trim();

    }

}