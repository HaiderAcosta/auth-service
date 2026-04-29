package com.ecomerce.auth.domain.gateway;


public interface PasswordService {
    boolean coincide(String passwordPlano, String passwordHash);
    String encriptar(String passwordPlano);
}