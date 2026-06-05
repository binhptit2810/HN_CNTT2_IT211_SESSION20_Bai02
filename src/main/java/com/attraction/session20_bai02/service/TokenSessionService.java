package com.attraction.session20_bai02.service;

import com.attraction.session20_bai02.entity.Account;
import com.attraction.session20_bai02.entity.TokenSession;
import com.attraction.session20_bai02.repository.TokenSessionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TokenSessionService {

    private final TokenSessionRepository tokenSessionRepository;

    public void saveRefreshToken(
            Account account,
            String refreshToken
    ) {

        TokenSession session =
                TokenSession.builder()
                        .account(account)
                        .refreshTokenValue(refreshToken)
                        .revoked(false)
                        .expired(false)
                        .build();

        tokenSessionRepository.save(session);
    }

    public void revokeAllSessions(
            Account account
    ) {

        List<TokenSession> sessions =
                tokenSessionRepository
                        .findByAccountAndRevokedFalseAndExpiredFalse(
                                account
                        );

        sessions.stream()
                .forEach(session -> {
                    session.setRevoked(true);
                    session.setExpired(true);
                });

        tokenSessionRepository.saveAll(sessions);
    }
}