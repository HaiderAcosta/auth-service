package com.ecomerce.auth.infrastructure.entrypoints.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UsuarioResponseDto {

    private String cedula;
    private String nombre;
    private String email;
    private String telefono;
    private Integer edad;
    private String rol;
}
