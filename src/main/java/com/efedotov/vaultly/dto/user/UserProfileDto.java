package com.efedotov.vaultly.dto.user;

import java.util.Objects;
import java.util.UUID;
import java.util.regex.Pattern;

public record UserProfileDto(
        UUID id,
        String email,
        String username,
        String firstName,
        String lastName,
        String avatarUrl,
        long storageUsed,
        long storageLimit,
        String publicKey,
        boolean totpEnabled) {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "\\A[A-Za-z0-9._%+-]{1,64}@"
                    + "(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+"
                    + "[A-Za-z]{2,63}\\z");

    private static final Pattern USERNAME_PATTERN = Pattern.compile("\\A[a-zA-Z0-9_.-]{3,50}\\z");

    private static final Pattern NAME_PATTERN = Pattern.compile("\\A[a-zA-Z0-9_.-]{3,255}\\z");

    public UserProfileDto {
        Objects.requireNonNull(id, "id не может быть null");
        Objects.requireNonNull(email, "email не может быть null");
        Objects.requireNonNull(username, "username не может быть null");
        Objects.requireNonNull(firstName, "firstName не может быть null");
        Objects.requireNonNull(lastName, "lastName не может быть null");
        Objects.requireNonNull(publicKey, "publicKey не может быть null");

        email = email.trim();
        username = username.trim();
        firstName = firstName.trim();
        lastName = lastName.trim();
        publicKey = publicKey.trim();

        if (!EMAIL_PATTERN.matcher(email).matches()) {
            throw new IllegalArgumentException("email не соответствует формату");
        }
        if (!USERNAME_PATTERN.matcher(username).matches()) {
            throw new IllegalArgumentException("username: 3..50 символов, [a-zA-Z0-9_.-]");
        }
        if (!NAME_PATTERN.matcher(firstName).matches()) {
            throw new IllegalArgumentException("firstName не соответствует правилам");
        }
        if (!NAME_PATTERN.matcher(lastName).matches()) {
            throw new IllegalArgumentException("lastName не соответствует правилам");
        }
        if (publicKey.isBlank()) {
            throw new IllegalArgumentException("publicKey не может быть пустым");
        }
        if (storageUsed < 0 || storageLimit < 0) {
            throw new IllegalArgumentException("storageUsed/storageLimit не могут быть отрицательными");
        }
    }
}