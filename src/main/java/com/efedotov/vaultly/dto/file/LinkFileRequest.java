package com.efedotov.vaultly.dto.file;

import java.util.UUID;

public record LinkFileRequest(
        UUID fileContentId,
        String fileName,
        UUID folderId,
        boolean isPublic) {

    public LinkFileRequest {
        if (fileContentId == null) {
            throw new IllegalArgumentException("fileContentId не может быть пустым");
        }
        if (fileName != null) {
            fileName = fileName.trim();
            if (fileName.length() > 500) {
                throw new IllegalArgumentException("fileName не должен превышать 500 символов");
            }
        }
    }
}