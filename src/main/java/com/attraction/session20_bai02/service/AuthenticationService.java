package com.attraction.session20_bai02.service;

import com.attraction.session20_bai02.dto.LoginRequest;
import com.attraction.session20_bai02.dto.LoginResponse;
import com.attraction.session20_bai02.entity.Account;
import com.attraction.session20_bai02.entity.TokenSession;
import com.attraction.session20_bai02.repository.AccountRepository;
import com.attraction.session20_bai02.repository.TokenSessionRepository;
import com.attraction.session20_bai02.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.
        UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final AccountRepository accountRepository;
    private final JwtService jwtService;
    private final TokenSessionRepository tokenSessionRepository;
    private final TokenSessionService tokenSessionService;

    public LoginResponse login(
            LoginRequest request
    ) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        Account account =
                accountRepository
                        .findByUsername(request.getUsername())
                        .orElseThrow();

        String accessToken =
                jwtService.generateAccessToken(account);

        String refreshToken =
                jwtService.generateRefreshToken(account);

        tokenSessionService.saveRefreshToken(
                account,
                refreshToken
        );

        return LoginResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public LoginResponse refresh(
            String refreshToken
    ) {

        TokenSession session =
                tokenSessionRepository
                        .findByRefreshTokenValue(refreshToken)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Refresh token invalid"
                                )
                        );

        if (session.isRevoked()
                || session.isExpired()) {

            throw new RuntimeException(
                    "Refresh token revoked"
            );
        }

        Account account =
                session.getAccount();

        String newAccessToken =
                jwtService.generateAccessToken(account);

        return LoginResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public void logout(
            String accessToken
    ) {

        String username =
                jwtService.extractUsername(accessToken);

        Account account =
                accountRepository
                        .findByUsername(username)
                        .orElseThrow();

        tokenSessionService.revokeAllSessions(account);

        SecurityContextHolder.clearContext();
    }
}