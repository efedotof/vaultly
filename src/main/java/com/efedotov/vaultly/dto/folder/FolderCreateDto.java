package com.efedotov.vaultly.dto.folder;

import java.util.UUID;

public record FolderCreateDto(
        String name,
        UUID parentFolderId,
        Boolean isHidden,
        String hiddenFolderKey,
        String password,
        String description) {

    public FolderCreateDto {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя папки обязательно");
        }
        name = name.trim();
        if (name.length() > 255) {
            throw new IllegalArgumentException("name не должно превышать 255 символов");
        }
        if (hiddenFolderKey != null && hiddenFolderKey.length() > 255) {
            throw new IllegalArgumentException("hiddenFolderKey не должен превышать 255 символов");
        }
        if (password != null && password.length() > 128) {
            throw new IllegalArgumentException("password не должен превышать 128 символов");
        }
        if (description != null && description.length() > 500) {
            throw new IllegalArgumentException("description не должно превышать 500 символов");
        }
        isHidden = isHidden != null && isHidden;
    }
}