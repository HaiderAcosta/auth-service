package com.ecomerce.auth.infrastructure.adapters.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioData, String> {

    Optional<UsuarioData> findByEmail(String email);

    boolean existsByEmail(String email);
}