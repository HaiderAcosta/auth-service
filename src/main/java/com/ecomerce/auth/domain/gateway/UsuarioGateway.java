package com.ecomerce.auth.domain.gateway;

import com.ecomerce.auth.domain.model.Usuario;
import java.util.Optional;

public interface UsuarioGateway {

    Usuario guardarUsuario(Usuario usuario);

    Optional<Usuario> buscarPorCedula(String cedula);

    Optional<Usuario> buscarPorEmail(String email);

    boolean existePorEmail(String email);

    void eliminarUsuario(String cedula);
}
