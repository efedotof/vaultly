package com.efedotov.vaultly.controller;

import java.util.UUID;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efedotov.vaultly.dto.user.RecoveryDataResponse;
import com.efedotov.vaultly.dto.user.UpdateKeysRequest;
import com.efedotov.vaultly.dto.user.UpdateRecoveryKeysRequest;
import com.efedotov.vaultly.dto.user.UpdateUserRequest;
import com.efedotov.vaultly.dto.user.UserProfileDto;
import com.efedotov.vaultly.security.CustomUserDetails;
import com.efedotov.vaultly.service.user.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/")
    public UserProfileDto getCurrentUserProfile(
            @AuthenticationPrincipal CustomUserDetails currentUser) {
        return userService.getUserProfile(currentUser.getUserId());
    }

    @PutMapping("/")
    public UserProfileDto updateCurrentUser(
            @Valid @RequestBody UpdateUserRequest request,
            @AuthenticationPrincipal CustomUserDetails currentUser) {

        return userService.updateUser(currentUser.getUserId(), request);
    }

    @GetMapping("/{id}")
    public UserProfileDto getUserProfileById(@PathVariable UUID id) {
        return userService.getUserProfile(id);
    }

    // TODO:сделай возврат ответа нормальный
    @PostMapping("/keys/recovery/update")
    public void updateRecoveryKeys(
            @AuthenticationPrincipal CustomUserDetails user,
            @Valid @RequestBody UpdateRecoveryKeysRequest request) {

        userService.updateRecoveryKeys(user.getUserId(), request);
    }

    @GetMapping("/me/recovery-data")
    public RecoveryDataResponse getRecoveryData(
            @AuthenticationPrincipal CustomUserDetails user) {
        return userService.getRecoveryData(user.getUserId());
    }

    // TODO:сделай возврат ответа нормальный
    @PostMapping("/keys/update")
    public void updateKeys(
            @AuthenticationPrincipal CustomUserDetails user,
            @Valid @RequestBody UpdateKeysRequest request) {
        userService.updateKeys(user.getUserId(), request);

    }
}