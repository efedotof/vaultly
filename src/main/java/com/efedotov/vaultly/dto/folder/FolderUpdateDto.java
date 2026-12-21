package com.efedotov.vaultly.dto.folder;

public record FolderUpdateDto(String name, String description) {

    public FolderUpdateDto {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Новое имя обязательно");
        }
        name = name.trim();
        if (name.length() > 255) {
            throw new IllegalArgumentException("name не должно превышать 255 символов");
        }
        if (description != null && description.length() > 500) {
            throw new IllegalArgumentException("description не должно превышать 500 символов");
        }
    }
}