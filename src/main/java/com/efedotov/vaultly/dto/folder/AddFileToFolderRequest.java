package com.efedotov.vaultly.dto.folder;

import java.util.UUID;

public record AddFileToFolderRequest(UUID fileId) {

    public AddFileToFolderRequest {
        if (fileId == null) {
            throw new IllegalArgumentException("fileId не может быть null");
        }
    }
}