package com.ecomerce.auth.infrastructure.config;

import com.ecomerce.auth.domain.gateway.PasswordService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class BcryptPasswordService implements PasswordService {

    private final PasswordEncoder passwordEncoder;

    @Override
    public boolean coincide(String passwordPlano, String passwordHash) {
        return passwordEncoder.matches(passwordPlano, passwordHash);
    }

    @Override
    public String encriptar(String passwordPlano) {
        return passwordEncoder.encode(passwordPlano);
    }
}