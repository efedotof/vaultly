package com.efedotov.vaultly.dto.device;

import java.util.regex.Pattern;

public record DeviceRegisterRequest(String deviceName, String deviceType, String uniqueId, String publicKey) {

    private static final Pattern DEVICENAME_PATTERN = Pattern.compile("\\A[a-zA-Z0-9 _.-]{1,255}\\z");
    private static final Pattern DEVICETYPE_PATTERN = Pattern.compile("\\A[a-zA-Z0-9_.-]{1,50}\\z");
    private static final Pattern UNIQUEID_PATTERN = Pattern.compile("\\A[a-zA-Z0-9_.:-]{1,255}\\z");

    public DeviceRegisterRequest {
        deviceName = requireMatch(deviceName, DEVICENAME_PATTERN, "deviceName");
        deviceType = requireMatch(deviceType, DEVICETYPE_PATTERN, "deviceType");
        uniqueId = requireMatch(uniqueId, UNIQUEID_PATTERN, "uniqueId");

        if (publicKey == null || publicKey.isBlank()) {
            throw new IllegalArgumentException("publicKey не может быть пустым");
        }
        publicKey = publicKey.trim();
    }

    private static String requireMatch(String value, Pattern pattern, String field) {
        if (value == null || value.isBlank() || !pattern.matcher(value).matches()) {
            throw new IllegalArgumentException(field + " пустое или не соответствует правилам");
        }
        return value.trim();
    }
}
