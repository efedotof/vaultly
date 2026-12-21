package com.efedotov.vaultly.dto.auth;

public record RecoveryChallengeResponse(String challenge, long expiresInSeconds) {

    public RecoveryChallengeResponse {
        if (challenge == null || challenge.isBlank())
            throw new IllegalArgumentException("challenge не может быть пустым");
        if (expiresInSeconds < 0L)
            throw new IllegalArgumentException("expiresInSeconds не может быть отрицательным");

        challenge = challenge.trim();
    }

}