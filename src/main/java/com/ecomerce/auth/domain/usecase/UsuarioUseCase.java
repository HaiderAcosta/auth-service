package com.ecomerce.auth.domain.usecase;

import com.ecomerce.auth.domain.exception.CredencialesInvalidasException;
import com.ecomerce.auth.domain.exception.UsuarioAlreadyExistsException;
import com.ecomerce.auth.domain.exception.UsuarioNotFoundException;
import com.ecomerce.auth.domain.gateway.PasswordService;
import com.ecomerce.auth.domain.gateway.UsuarioGateway;
import com.ecomerce.auth.domain.model.Usuario;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
public class UsuarioUseCase {

    private final UsuarioGateway usuarioGateway;
    private final PasswordService passwordService;

    public Usuario registrarUsuario(Usuario usuario) {
        log.info("Intentando registrar usuario con email: {}", usuario.getEmail());

        if (usuarioGateway.existePorEmail(usuario.getEmail())) {
            throw new UsuarioAlreadyExistsException(usuario.getEmail());
        }

        usuario.setPassword(passwordService.encriptar(usuario.getPassword()));
        Usuario guardado = usuarioGateway.guardarUsuario(usuario);
        log.info("Usuario registrado con cédula: {}", guardado.getCedula());
        return guardado;
    }

    public Usuario login(String email, String password) {
        log.info("Intento de login con email: {}", email);

        Usuario usuario = usuarioGateway.buscarPorEmail(email)
                .orElseThrow(CredencialesInvalidasException::new);

        if (!passwordService.coincide(password, usuario.getPassword())) {
            throw new CredencialesInvalidasException();
        }

        return usuario;
    }

    public Usuario buscarUsuario(String cedula) {
        log.info("Buscando usuario con cédula: {}", cedula);
        return usuarioGateway.buscarPorCedula(cedula)
                .orElseThrow(() -> new UsuarioNotFoundException(cedula));
    }

    public void eliminarUsuario(String cedula) {
        log.info("Eliminando usuario con cédula: {}", cedula);
        usuarioGateway.buscarPorCedula(cedula)
                .orElseThrow(() -> new UsuarioNotFoundException(cedula));
        usuarioGateway.eliminarUsuario(cedula);
    }
}
