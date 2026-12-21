package com.efedotov.vaultly.dto.auth;

import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Pattern;

public record AuthResponse(
        String accessToken,
        UUID userId,
        String email,
        String username,
        long storageUsed,
        long storageLimit,
        Set<String> roles,
        boolean totpEnabled) {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "\\A[A-Za-z0-9._%+-]{1,64}@"
                    + "(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+"
                    + "[A-Za-z]{2,63}\\z");

    private static final Pattern USERNAME_PATTERN = Pattern.compile("\\A[a-zA-Z0-9_.-]{3,50}\\z");

    public AuthResponse {
        Objects.requireNonNull(accessToken, "accessToken не может быть пустым");
        Objects.requireNonNull(userId, "userId не может быть пустым");
        Objects.requireNonNull(email, "email не может быть пустым");
        Objects.requireNonNull(username, "username не может быть пустым");
        Objects.requireNonNull(roles, "roles не может быть пустым");

        accessToken = accessToken.trim();
        email = email.trim();
        username = username.trim();

        if (accessToken.isBlank()) {
            throw new IllegalArgumentException("accessToken не может быть пустым");
        }
        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("email не соответствует формату");
        }
        if (!USERNAME_PATTERN.matcher(username).matches()) {
            throw new IllegalArgumentException("username: 3..50 символов, [a-zA-Z0-9_.-]");
        }
        if (storageUsed < 0 || storageLimit < 0) {
            throw new IllegalArgumentException("storageUsed/storageLimit не могут быть отрицательными");
        }
        roles = Set.copyOf(roles);
    }
}