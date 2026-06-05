package com.attraction.session20_bai02.repository;

import com.attraction.session20_bai02.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AccountRepository
        extends JpaRepository<Account, Long> {

    Optional<Account> findByUsername(String username);
}