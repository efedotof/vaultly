package com.efedotov.vaultly.dto.pair;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public record PairBlobResponse(
        UUID pairingId,
        String responderPublicKey,
        String responderAlgorithm,
        String blobCiphertext,
        String blobNonce,
        String blobAlgorithm,
        LocalDateTime expiresAt) {

    public PairBlobResponse {
        Objects.requireNonNull(pairingId, "pairingId не может быть пустым");
        Objects.requireNonNull(responderPublicKey, "responderPublicKey не может быть пустым");
        Objects.requireNonNull(responderAlgorithm, "responderAlgorithm не может быть пустым");
        Objects.requireNonNull(blobCiphertext, "blobCiphertext не может быть пустым");
        Objects.requireNonNull(blobNonce, "blobNonce не может быть пустым");
        Objects.requireNonNull(blobAlgorithm, "blobAlgorithm не может быть пустым");
        Objects.requireNonNull(expiresAt, "expiresAt не может быть пустым");
    }
}