package com.example.session19_ex03.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TokenCleanupService {

    private final RefreshTokenService refreshTokenService;

    public void executeCleanupJob() {
        refreshTokenService.removeExpiredTokens();
        System.out.println("Expired refresh tokens cleaned");
    }
}