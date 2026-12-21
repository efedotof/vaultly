package com.efedotov.vaultly.dto.file;

import java.util.Objects;

public record DecryptionMetadata(
        String presignedUrl,
        String encryptedKey,
        String iv,
        long originalSize,
        String mimeType,
        String fileName) {

    public DecryptionMetadata {
        Objects.requireNonNull(presignedUrl, "presignedUrl не может быть пустым");
        Objects.requireNonNull(encryptedKey, "encryptedKey не может быть пустым");
        Objects.requireNonNull(iv, "iv не может быть пустым");
        Objects.requireNonNull(mimeType, "mimeType не может быть пустым");
        Objects.requireNonNull(fileName, "fileName не может быть пустым");
    }
}