package com.example.session19_ex03.controller;

import com.example.session19_ex03.dto.ApiResponse;
import com.example.session19_ex03.dto.LogoutRequest;
import com.example.session19_ex03.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
public class AuthController {

    private final RefreshTokenService refreshTokenService;

    @PostMapping("/logout")
    public ResponseEntity<ApiResponse> logout(@RequestHeader("X-USER-ID") Long userId, @RequestBody LogoutRequest request) {
        refreshTokenService.logoutCurrentDevice(userId, request.getDeviceId());

        return ResponseEntity.ok(new ApiResponse("Current device logged out successfully"));
    }

    @PostMapping("/logoutAllDevices")
    public ResponseEntity<ApiResponse> logoutAllDevices(@RequestHeader("X-USER-ID") Long userId) {
        refreshTokenService.logoutAllDevices(userId);

        return ResponseEntity.ok(new ApiResponse("All devices logged out successfully"));
    }
}