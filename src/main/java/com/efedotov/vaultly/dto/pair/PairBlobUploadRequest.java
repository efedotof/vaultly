package com.efedotov.vaultly.dto.pair;

public record PairBlobUploadRequest(
        String responderPublicKey,
        String responderAlgorithm,
        String blobCiphertext,
        String blobNonce,
        String blobAlgorithm) {

    public PairBlobUploadRequest {
        responderPublicKey = requireNotBlank(responderPublicKey, "responderPublicKey", 200);
        responderAlgorithm = requireNotBlank(responderAlgorithm, "responderAlgorithm", 32);
        blobCiphertext = requireNotBlank(blobCiphertext, "blobCiphertext", 16_384);
        blobNonce = requireNotBlank(blobNonce, "blobNonce", 64);
        blobAlgorithm = requireNotBlank(blobAlgorithm, "blobAlgorithm", 64);
    }

    private static String requireNotBlank(String value, String field, int max) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " не может быть пустым");
        }
        String trimmed = value.trim();
        if (trimmed.length() > max) {
            throw new IllegalArgumentException(field + " не должен превышать " + max + " символов");
        }
        return trimmed;
    }
}