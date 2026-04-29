package com.ecomerce.auth.domain.exception;

public class UsuarioNotFoundException extends RuntimeException {

    public UsuarioNotFoundException(String cedula) {
        super("No se encontró un usuario con cédula: " + cedula);
    }
}