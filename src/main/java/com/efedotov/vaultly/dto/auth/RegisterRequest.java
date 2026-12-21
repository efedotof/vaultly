package com.efedotov.vaultly.dto.auth;

import java.util.regex.Pattern;

public record RegisterRequest(
        String username,
        String password,
        String firstName,
        String lastName,
        String publicKey,
        String email) {

    private static final String USERNAME_REGEX = "^[a-zA-Z0-9_.-]{3,50}$";
    private static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9]).{12,64}$";
    private static final String EMAIL_REGEX = "^[A-Za-z0-9._%+-]{1,64}@"
            + "(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+"
            + "[A-Za-z]{2,63}$";

    private static final String FIRST_AND_LAST_NAME_REGEX = "^[a-zA-Z0-9_.-]{3, 255}&";

    private static final Pattern USERNAME_PATTERN = Pattern.compile(USERNAME_REGEX);
    private static final Pattern PASSWORD_PATTERN = Pattern.compile(PASSWORD_REGEX);
    private static final Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);
    private static final Pattern FIRST_AND_LAST_PATTERN = Pattern.compile(FIRST_AND_LAST_NAME_REGEX);

    public RegisterRequest {
        if (username == null ||
                username.isBlank() ||
                !USERNAME_PATTERN.matcher(username).matches())
            throw new IllegalArgumentException("Проверьте правильном заполнения данных");

        if (password == null || password.isBlank() || !PASSWORD_PATTERN.matcher(password).matches())
            throw new IllegalArgumentException("Проверьте правильном заполнения данных");

        if (firstName == null || firstName.isBlank() || lastName == null || lastName.isBlank()
                || !FIRST_AND_LAST_PATTERN.matcher(firstName).matches()
                || !FIRST_AND_LAST_PATTERN.matcher(lastName).matches())
            throw new IllegalArgumentException("Проверьте правильном заполнения данных");

        if (publicKey == null || publicKey.isBlank())
            throw new IllegalArgumentException("Проверьте правильном заполнения данных");

        if (email == null || email.isBlank() || !EMAIL_PATTERN.matcher(email).matches())
            throw new IllegalArgumentException("Проверьте правильном заполнения данных");
        username = username.trim();
        password = password.trim();
        firstName = firstName.trim();
        lastName = lastName.trim();
        publicKey = publicKey.trim();
        email = email.trim();
    }
}