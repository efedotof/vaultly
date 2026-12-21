package com.efedotov.vaultly.dto.user;

import java.util.regex.Pattern;

public record UpdateUserRequest(
        String username,
        String firstName,
        String lastName) {

    private static final Pattern USERNAME_PATTERN = Pattern.compile("\\A[a-zA-Z0-9_.-]+\\z");

    public UpdateUserRequest {
        if (username != null) {
            username = username.trim();
            if (username.length() < 3 || username.length() > 50) {
                throw new IllegalArgumentException("username должен быть от 3 до 50 символов");
            }
            if (!USERNAME_PATTERN.matcher(username).matches()) {
                throw new IllegalArgumentException("Username: a-z, A-Z, 0-9, _, ., -");
            }
        }
        if (firstName != null) {
            firstName = firstName.trim();
            if (firstName.length() > 100) {
                throw new IllegalArgumentException("firstName не должен превышать 100 символов");
            }
        }
        if (lastName != null) {
            lastName = lastName.trim();
            if (lastName.length() > 100) {
                throw new IllegalArgumentException("lastName не должен превышать 100 символов");
            }
        }
    }
}