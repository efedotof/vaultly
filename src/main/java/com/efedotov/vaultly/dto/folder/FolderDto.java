package com.efedotov.vaultly.dto.folder;

import java.time.LocalDateTime;
import java.util.UUID;
import com.efedotov.vaultly.model.FolderType;

public record FolderDto(
        UUID id,
        String name,
        String path,
        FolderType type,
        Boolean isHidden,
        Boolean isLocked,
        String allowedUsers,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        UUID parentFolderId,
        String parentFolderName,
        int countSubfolders,
        int countFiles

) {
    public FolderDto {
        if (id == null)
            exceptions("id");
        if (name == null || path.isBlank())
            exceptions("name");
        if (path == null || path.isBlank())
            exceptions("path");
        if (allowedUsers == null || allowedUsers.isBlank())
            exceptions("allowedUsers");
        name = name.trim();
        path = path.trim();
        parentFolderId = parentFolderId == null ? null : parentFolderId;
        parentFolderName = parentFolderName == null || parentFolderName.isBlank() ? null : parentFolderName.trim();
    }

    private static void exceptions(String filds) {
        throw new IllegalArgumentException(filds + " не может быть нулевым");
    }

}