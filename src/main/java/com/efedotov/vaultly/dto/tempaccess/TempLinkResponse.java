package com.efedotov.vaultly.dto.tempaccess;

import java.time.LocalDateTime;
import java.util.Objects;

public record TempLinkResponse(
        String token,
        String accessUrl,
        LocalDateTime expiresAt,
        Integer maxDownloads,
        int downloadsCount) {

    public TempLinkResponse {
        Objects.requireNonNull(token, "token не может быть пустым");
        Objects.requireNonNull(accessUrl, "accessUrl не может быть пустым");
        Objects.requireNonNull(expiresAt, "expiresAt не может быть пустым");
    }
}