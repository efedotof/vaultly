package com.efedotov.vaultly.dto.device;

import java.util.regex.Pattern;

public record DeviceUpdateRequest(String deviceName, boolean isActive) {

    private static final Pattern DEVICENAME_PATTERN = Pattern.compile("\\A[a-zA-Z0-9 _.-]{1,255}\\z");

    public DeviceUpdateRequest {
        if (deviceName != null) {
            deviceName = deviceName.trim();
            if (deviceName.isEmpty() || !DEVICENAME_PATTERN.matcher(deviceName).matches()) {
                throw new IllegalArgumentException("deviceName не соответствует правилам");
            }
        }
    }
}