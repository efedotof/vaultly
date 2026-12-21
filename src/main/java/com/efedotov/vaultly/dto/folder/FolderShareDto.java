package com.efedotov.vaultly.dto.folder;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

public record FolderShareDto(
        UUID folderId,
        List<UUID> userIds,
        Boolean canEdit,
        Boolean canDelete,
        Boolean canShare,
        String message,
        LocalDateTime expiresAt) {

    public FolderShareDto {
        if (folderId == null) {
            throw new IllegalArgumentException("folderId не может быть null");
        }
        if (userIds == null || userIds.isEmpty()) {
            throw new IllegalArgumentException("userIds не должен быть пустым");
        }
        if (userIds.size() > 100) {
            throw new IllegalArgumentException("userIds: не более 100 записей за раз");
        }
        if (userIds.stream().anyMatch(Objects::isNull)) {
            throw new IllegalArgumentException("userIds не должен содержать null");
        }
        userIds   = List.copyOf(userIds);
        canEdit   = canEdit   != null && canEdit;
        canDelete = canDelete != null && canDelete;
        canShare  = canShare  != null && canShare;
    }
}