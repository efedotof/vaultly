package com.efedotov.vaultly.dto.tempaccess;

import java.time.LocalDateTime;
import java.util.Objects;

public record TempLinkInfo(
        String fileName,
        LocalDateTime expiresAt,
        String mimeType,
        boolean hasPassword) {

    public TempLinkInfo {
        Objects.requireNonNull(fileName, "fileName не может быть пустым");
        Objects.requireNonNull(expiresAt, "expiresAt не может быть пустым");
        Objects.requireNonNull(mimeType, "mimeType не может быть пустым");
    }
}