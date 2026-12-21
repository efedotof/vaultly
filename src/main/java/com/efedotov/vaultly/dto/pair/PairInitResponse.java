package com.efedotov.vaultly.dto.pair;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public record PairInitResponse(UUID pairingId, LocalDateTime expiresAt) {

    public PairInitResponse {
        Objects.requireNonNull(pairingId, "pairingId не может быть пустым");
        Objects.requireNonNull(expiresAt, "expiresAt не может быть пустым");
    }
}