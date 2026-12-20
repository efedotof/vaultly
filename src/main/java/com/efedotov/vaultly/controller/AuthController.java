package com.efedotov.vaultly.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.efedotov.vaultly.dto.auth.AuthResponse;
import com.efedotov.vaultly.dto.auth.LoginRequest;
import com.efedotov.vaultly.dto.auth.LoginWithTotpRequest;
import com.efedotov.vaultly.dto.auth.LogoutRequest;
import com.efedotov.vaultly.dto.auth.RecoverRequest;
import com.efedotov.vaultly.dto.auth.RecoveryChallengeRequest;
import com.efedotov.vaultly.dto.auth.RecoveryChallengeResponse;
import com.efedotov.vaultly.dto.auth.RegisterRequest;
import com.efedotov.vaultly.dto.auth.TokenValidationRequest;
import com.efedotov.vaultly.dto.auth.TotpDisableRequest;
import com.efedotov.vaultly.dto.auth.TotpSetupResponse;
import com.efedotov.vaultly.dto.auth.TotpVerifyRequest;
import com.efedotov.vaultly.dto.auth.TotpVerifyResponse;
import com.efedotov.vaultly.security.CustomUserDetails;
import com.efedotov.vaultly.service.auth.AuthService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest request,
            HttpServletRequest httpRequest) {
        return authService.registration(request);

    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest request,
            HttpServletRequest httpRequest) {

        return authService.login(request);

    }

    @PostMapping("/login/totp")
    public AuthResponse loginWithTotp(@Valid @RequestBody LoginWithTotpRequest request,
            HttpServletRequest httpRequest) {
        return authService.loginWithTotp(request);

    }

    @PostMapping("/totp/setup")
    public TotpSetupResponse setupTotp(@AuthenticationPrincipal CustomUserDetails user) {
        return authService.setupTotp(user.getUserId());

    }

    @PostMapping("/totp/verify")
    public TotpVerifyResponse verifyTotp(
            @AuthenticationPrincipal CustomUserDetails user,
            @Valid @RequestBody TotpVerifyRequest request) {

        return authService.verifyAndEnableTotp(
                user.getUserId(), request.getCode());
    }

    // TODO: реализовать проверку и возврат ответа
    @PostMapping("/totp/disable")
    public void disableTotp(
            @AuthenticationPrincipal CustomUserDetails user,
            @Valid @RequestBody TotpDisableRequest request) {

        authService.disableTotp(user.getUserId(), request.getCode());

    }

    @PostMapping("/validate")
    public AuthResponse validateToken(@Valid @RequestBody TokenValidationRequest request) {
        return authService.validateToken(request.getToken());

    }

    // TODO: реализовать проверку реально ли вышел пользователь и отдавать ответ
    @PostMapping("/logout")
    public void logout(@RequestBody LogoutRequest request) {
        authService.logout(request.getToken());

    }

    @PostMapping("/recover")
    public AuthResponse recoverAccess(@Valid @RequestBody RecoverRequest request,
            HttpServletRequest httpRequest) {

        return authService.recoverAccess(request);

    }

    @PostMapping("/recover/challenge")
    public RecoveryChallengeResponse recoverChallenge(
            @Valid @RequestBody RecoveryChallengeRequest request,
            HttpServletRequest httpRequest) {

        return authService.createRecoveryChallenge(request);

    }

}