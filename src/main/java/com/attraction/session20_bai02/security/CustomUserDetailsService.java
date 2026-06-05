package com.attraction.session20_bai02.security;

import com.attraction.session20_bai02.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService
        implements UserDetailsService {

    private final AccountRepository accountRepository;

    @Override
    public UserDetails loadUserByUsername(
            String username
    ) throws UsernameNotFoundException {

        var account =
                accountRepository
                        .findByUsername(username)
                        .orElseThrow();

        return new User(
                account.getUsername(),
                account.getPassword(),
                account.getRoles()
                        .stream()
                        .map(role ->
                                new SimpleGrantedAuthority(
                                        role.getRoleName()))
                        .toList()
        );
    }
}