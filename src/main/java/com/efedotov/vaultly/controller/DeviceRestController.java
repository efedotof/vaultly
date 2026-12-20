package com.efedotov.vaultly.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efedotov.vaultly.dto.device.DeviceRegisterRequest;
import com.efedotov.vaultly.dto.device.DeviceResponse;
import com.efedotov.vaultly.dto.device.DeviceUpdateRequest;
import com.efedotov.vaultly.security.CustomUserDetails;
import com.efedotov.vaultly.service.device.DeviceService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/device")
@RequiredArgsConstructor
@Slf4j
public class DeviceRestController {

    private final DeviceService deviceService;

    @PostMapping("/register")
    public DeviceResponse registerDevice(@Valid @RequestBody DeviceRegisterRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {

                return deviceService.registerDevice(request, user.getUserId());
       
    }

    @GetMapping("/me-device")
    public List<DeviceResponse> getUserDevices(@AuthenticationPrincipal CustomUserDetails user) {

        return deviceService.getUserDevices(user.getUserId());
      
    }

    @PutMapping("/{deviceId}")
    public DeviceResponse updateDevice(@PathVariable UUID deviceId,
            @RequestBody DeviceUpdateRequest request,
            @AuthenticationPrincipal CustomUserDetails user) {
            
                return deviceService.updateDevice(deviceId, request, user.getUserId());
       
    }


    //TODO: реализовать возврат ответа
    @PostMapping("/{deviceId}/deactivate")
    public void deactivateDevice(@PathVariable UUID deviceId,
            @AuthenticationPrincipal CustomUserDetails user) {
                deviceService.deactivateDevice(deviceId, user.getUserId());
      
    }

      //TODO: реализовать возврат ответа
    @DeleteMapping("/{deviceId}")
    public void deleteDevice(@PathVariable UUID deviceId,
            @AuthenticationPrincipal CustomUserDetails user) {
                   deviceService.deleteDevice(deviceId, user.getUserId());
       
    }
}