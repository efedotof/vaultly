package com.efedotov.vaultly.dto.tempaccess;

import java.time.LocalDateTime;
import java.util.UUID;

public record CreateTempLinkRequest(
        UUID fileId,
        LocalDateTime expiresAt,
        Integer maxDownloads,
        String password) {

    public CreateTempLinkRequest {
        if (fileId == null) {
            throw new IllegalArgumentException("fileId не может быть пустым");
        }
        if (expiresAt == null) {
            throw new IllegalArgumentException("expiresAt не может быть пустым");
        }
        if (maxDownloads != null && (maxDownloads < 1 || maxDownloads > 100_000)) {
            throw new IllegalArgumentException("maxDownloads должен быть в диапазоне 1..100000");
        }
        if (password != null && password.length() > 128) {
            throw new IllegalArgumentException("password не должен превышать 128 символов");
        }
    }
}