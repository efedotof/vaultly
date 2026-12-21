package com.efedotov.vaultly.dto.folder;

public record FolderPasswordDto(String password) {

    public FolderPasswordDto {
        if (password != null && password.length() > 128) {
            throw new IllegalArgumentException("password не должен превышать 128 символов");
        }
    }
}