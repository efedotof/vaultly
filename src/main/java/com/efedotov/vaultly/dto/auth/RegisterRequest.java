package com.efedotov.vaultly.dto.auth;

import java.util.regex.Pattern;

public record RegisterRequest(
        String username,
        String password,
        String firstName,
        String lastName,
        String publicKey,
        String email) {

    private static final Pattern USERNAME_PATTERN = Pattern.compile("\\A[a-zA-Z0-9_.-]{3,50}\\z");
    private static final Pattern PASSWORD_PATTERN = Pattern
            .compile("\\A(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{12,64}\\z");
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "\\A[A-Za-z0-9._%+-]{1,64}@"
                    + "(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+"
                    + "[A-Za-z]{2,63}\\z");
    private static final Pattern NAME_PATTERN = Pattern.compile("\\A[a-zA-Z0-9_.-]{3,255}\\z");

    public RegisterRequest {
        username = requireMatch(username, USERNAME_PATTERN, "username");
        if (password == null || !PASSWORD_PATTERN.matcher(password).matches()) {
            throw new IllegalArgumentException(
                    "password: 12..64 символа, минимум одна заглавная, строчная, цифра и спецсимвол");
        }
        firstName = requireMatch(firstName, NAME_PATTERN, "firstName");
        lastName = requireMatch(lastName, NAME_PATTERN, "lastName");

        if (publicKey == null || publicKey.isBlank()) {
            throw new IllegalArgumentException("publicKey не может быть пустым");
        }
        publicKey = publicKey.trim();

        email = requireMatch(email, EMAIL_PATTERN, "email");
    }

    private static String requireMatch(String value, Pattern pattern, String field) {
        if (value == null) {
            throw new IllegalArgumentException(field + " не может быть null");
        }
        String trimmed = value.trim();
        if (trimmed.isEmpty() || !pattern.matcher(trimmed).matches()) {
            throw new IllegalArgumentException(field + " не соответствует правилам");
        }
        return trimmed;
    }
}