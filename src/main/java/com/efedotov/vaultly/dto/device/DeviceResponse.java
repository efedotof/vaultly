package com.efedotov.vaultly.dto.device;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public record DeviceResponse(
        UUID id,
        String uniqueId,
        String deviceName,
        String deviceType,
        boolean isActive,
        LocalDateTime createdAt,
        LocalDateTime lastUsedAt) {

    public DeviceResponse {
        Objects.requireNonNull(id, "id не может быть пустым");
        Objects.requireNonNull(uniqueId, "uniqueId не может быть пустым");
        Objects.requireNonNull(deviceName, "deviceName не может быть пустым");
        Objects.requireNonNull(deviceType, "deviceType не может быть пустым");
        Objects.requireNonNull(createdAt, "createdAt не может быть пустым");

        if (uniqueId.isBlank() || deviceName.isBlank() || deviceType.isBlank()) {
            throw new IllegalArgumentException("обязательные строковые поля не могут быть пустыми");
        }
    }
}