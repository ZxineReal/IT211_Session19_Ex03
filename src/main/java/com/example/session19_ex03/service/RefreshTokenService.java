package com.example.session19_ex03.service;

import com.example.session19_ex03.entity.RefreshToken;
import com.example.session19_ex03.entity.User;
import com.example.session19_ex03.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository repository;

    public RefreshToken createRefreshToken(User user, String deviceId) {

        if (deviceId == null || deviceId.isBlank()) {
            deviceId = UUID.randomUUID().toString();
        }

        RefreshToken token = new RefreshToken();

        token.setUser(user);
        token.setDeviceId(deviceId);

        token.setToken(UUID.randomUUID().toString());
        token.setExpiryDate(Instant.now().plus(7, ChronoUnit.DAYS));

        return repository.save(token);
    }

    @Transactional
    public void logoutCurrentDevice(Long userId, String deviceId) {
        repository.deleteByUserIdAndDeviceId(userId, deviceId);
    }

    @Transactional
    public void logoutAllDevices(Long userId) {
        repository.deleteByUserId(userId);
    }

    @Transactional
    public void removeExpiredTokens() {
        repository.deleteByExpiryDateBefore(Instant.now());
    }
}