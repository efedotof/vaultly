package com.efedotov.vaultly.dto.file;

import java.time.LocalDateTime;
import java.util.UUID;

public record FileDto(
                UUID id,
                String name,
                String originalName,
                long size,
                String mimeType,
                boolean isEncrypted,
                boolean isPublic,
                boolean isNote,
                LocalDateTime createdAt,
                LocalDateTime updatedAt,
                UUID folderId,
                String folderName) {
        public FileDto {
                if (id == null)
                        throw new IllegalArgumentException("идентификатор не может быть пустым");
                if (size < 0L)
                        throw new IllegalArgumentException("Отрицательный размер файла");
                if (originalName == null || originalName.isBlank())
                        throw new IllegalArgumentException("Нет оригинального имени класса");
                if (name == null || name.isBlank())
                        throw new IllegalArgumentException("Имя файла не может быть нулевым");
                if (mimeType == null || mimeType.isBlank())
                        throw new IllegalArgumentException("mimeType не может быть пустым");

                originalName = originalName.trim();
                name = name.trim();
                mimeType = mimeType.trim();
                folderName = folderName == null || folderName.isBlank() ? null : folderName;
        }

}