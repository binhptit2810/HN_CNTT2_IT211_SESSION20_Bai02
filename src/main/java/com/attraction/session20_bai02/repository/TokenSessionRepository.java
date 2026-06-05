package com.attraction.session20_bai02.repository;

import com.attraction.session20_bai02.entity.Account;
import com.attraction.session20_bai02.entity.TokenSession;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository
        extends JpaRepository<TokenSession, Long> {

    Optional<TokenSession>
    findByRefreshTokenValue(String token);

    List<TokenSession>
    findByAccountAndRevokedFalseAndExpiredFalse(
            Account account
    );
}