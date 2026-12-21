package com.efedotov.vaultly.dto.folder;

import java.util.UUID;

public record FolderAccessDto(
        UUID folderId,
        String password,
        String hiddenFolderKey) {

    public FolderAccessDto {
        if (folderId == null) {
            throw new IllegalArgumentException("folderId не может быть null");
        }
        if (password != null && password.length() > 128) {
            throw new IllegalArgumentException("password не должен превышать 128 символов");
        }
        if (hiddenFolderKey != null && hiddenFolderKey.length() > 255) {
            throw new IllegalArgumentException("hiddenFolderKey не должен превышать 255 символов");
        }
    }
}