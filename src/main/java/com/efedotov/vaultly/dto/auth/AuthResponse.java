package com.efedotov.vaultly.dto.auth;

import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

import com.efedotov.vaultly.exception.BadRequestException;

public record AuthResponse(
        String accessToken,
        UUID userId,
        String email,
        String username,
        long storageUsed,
        long storageLimit,
        Set<String> roles,
        boolean totpEnabled) {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]{1,64}@"
            + "(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+"
            + "[A-Za-z]{2,63}$";

    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public AuthResponse {
        if (accessToken == null || accessToken.isBlank())
            throw new IllegalArgumentException("accessToken не должен быть пустым");
        if (userId == null)
            throw new IllegalArgumentException("userId не должен быть пустым");
        if (!EMAIL_PATTERN.matcher(email).matches())
            throw new BadRequestException("Неправильный email");
        if (username == null || username.isBlank())
            throw new IllegalArgumentException("username не должен быть пустым");
        if (storageUsed < 0L || storageLimit < 0L)
            throw new IllegalArgumentException("storageUser не может быть отрицательным");

        accessToken = accessToken.trim();
        email = email.trim();
        username = username.trim();

    }

}