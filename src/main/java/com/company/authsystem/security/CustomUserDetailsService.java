package com.company.authsystem.security;

import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.company.authsystem.entity.User;
import com.company.authsystem.repository.UserRepository;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepository repo;

    public CustomUserDetailsService(UserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        User user = repo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                Collections.singleton(() ->
                        "ROLE_" + user.getRole().name()
                )
        );
    }
}