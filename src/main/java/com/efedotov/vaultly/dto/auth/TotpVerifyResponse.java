package com.efedotov.vaultly.dto.auth;

import java.util.List;

public record TotpVerifyResponse(boolean success, List<String> backupCodes) {

    public TotpVerifyResponse {
        if (backupCodes.size() <= 0 || backupCodes.isEmpty())
            throw new IllegalArgumentException("backupCodes не может быть пустым");
    }
}