package com.ecomerce.auth.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Usuario {

    private String cedula;
    private String nombre;
    private String telefono;
    private String email;
    private String password;
    private Integer edad;
    private String rol;
}
