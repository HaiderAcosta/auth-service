package com.ecomerce.auth.infrastructure.adapters.jpa;

import com.ecomerce.auth.domain.gateway.UsuarioGateway;
import com.ecomerce.auth.domain.model.Usuario;
import com.ecomerce.auth.infrastructure.mapper.UsuarioMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Slf4j
@Repository
@RequiredArgsConstructor
public class UsuarioGatewayImpl implements UsuarioGateway {

    private final UsuarioJpaRepository usuarioJpaRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    public Usuario guardarUsuario(Usuario usuario) {
        UsuarioData data = usuarioMapper.toData(usuario);
        return usuarioMapper.toDomain(usuarioJpaRepository.save(data));
    }

    @Override
    public Optional<Usuario> buscarPorCedula(String cedula) {
        return usuarioJpaRepository.findById(cedula)
                .map(usuarioMapper::toDomain);
    }

    @Override
    public Optional<Usuario> buscarPorEmail(String email) {
        return usuarioJpaRepository.findByEmail(email)
                .map(usuarioMapper::toDomain);
    }

    @Override
    public boolean existePorEmail(String email) {
        return usuarioJpaRepository.existsByEmail(email);
    }

    @Override
    public void eliminarUsuario(String cedula) {
        usuarioJpaRepository.deleteById(cedula);
    }
}
