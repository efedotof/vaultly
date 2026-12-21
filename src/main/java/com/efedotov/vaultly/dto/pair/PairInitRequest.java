package com.efedotov.vaultly.dto.pair;

public record PairInitRequest(
        String initiatorPublicKey,
        String initiatorAlgorithm) {

    public PairInitRequest {
        initiatorPublicKey = requireNotBlank(initiatorPublicKey, "initiatorPublicKey", 200);
        initiatorAlgorithm = requireNotBlank(initiatorAlgorithm, "initiatorAlgorithm", 32);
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