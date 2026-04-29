package com.ecomerce.auth.application.config;

import com.ecomerce.auth.domain.gateway.PasswordService;
import com.ecomerce.auth.domain.gateway.UsuarioGateway;
import com.ecomerce.auth.domain.usecase.UsuarioUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public UsuarioUseCase usuarioUseCase(
            UsuarioGateway usuarioGateway,
            PasswordService passwordService
    ) {
        return new UsuarioUseCase(usuarioGateway, passwordService);
    }
}