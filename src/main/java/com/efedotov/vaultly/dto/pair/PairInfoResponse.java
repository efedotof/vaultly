package com.efedotov.vaultly.dto.pair;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public record PairInfoResponse(
        UUID pairingId,
        String initiatorPublicKey,
        String initiatorAlgorithm,
        LocalDateTime expiresAt,
        boolean blobAlreadySet) {

    public PairInfoResponse {
        Objects.requireNonNull(pairingId, "pairingId не может быть пустым");
        Objects.requireNonNull(initiatorPublicKey, "initiatorPublicKey не может быть пустым");
        Objects.requireNonNull(initiatorAlgorithm, "initiatorAlgorithm не может быть пустым");
        Objects.requireNonNull(expiresAt, "expiresAt не может быть пустым");
    }
}