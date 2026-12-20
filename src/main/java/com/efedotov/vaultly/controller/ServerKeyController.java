package com.efedotov.vaultly.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efedotov.vaultly.service.crypt.ServerKeyService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/server-key")
@RequiredArgsConstructor
@Slf4j
public class ServerKeyController {

    private final ServerKeyService serverKeyService;

    @GetMapping("/")
    public String getServerPublicKey() {
        return serverKeyService.getPublicKeyPem();
    }
}