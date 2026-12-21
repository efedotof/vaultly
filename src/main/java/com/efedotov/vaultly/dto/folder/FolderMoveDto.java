package com.efedotov.vaultly.dto.folder;

import java.util.List;
import java.util.UUID;

public record FolderMoveDto(
        List<UUID> fileIds,
        UUID targetFolderId,
        UUID sourceFolderId,
        Boolean copy) {

    public FolderMoveDto {
        if (fileIds == null || fileIds.isEmpty()) {
            throw new IllegalArgumentException("fileIds не может быть пустым");
        }
        if (fileIds.stream().anyMatch(java.util.Objects::isNull)) {
            throw new IllegalArgumentException("fileIds не должен содержать null");
        }
        fileIds = List.copyOf(fileIds);
        copy = copy != null && copy;
    }
}