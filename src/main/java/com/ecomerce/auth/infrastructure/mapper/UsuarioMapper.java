package com.ecomerce.auth.infrastructure.mapper;

import com.ecomerce.auth.domain.model.Usuario;
import com.ecomerce.auth.infrastructure.adapters.jpa.UsuarioData;
import com.ecomerce.auth.infrastructure.entrypoints.dto.UsuarioRequestDto;
import com.ecomerce.auth.infrastructure.entrypoints.dto.UsuarioResponseDto;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper {

    public Usuario toDomain(UsuarioRequestDto dto) {
        return Usuario.builder()
                .cedula(dto.getCedula())
                .nombre(dto.getNombre())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .telefono(dto.getTelefono())
                .edad(dto.getEdad())
                .rol(dto.getRol())
                .build();
    }

    public UsuarioData toData(Usuario usuario) {
        return UsuarioData.builder()
                .cedula(usuario.getCedula())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .password(usuario.getPassword())
                .telefono(usuario.getTelefono())
                .edad(usuario.getEdad())
                .rol(usuario.getRol())
                .build();
    }

    public Usuario toDomain(UsuarioData data) {
        return Usuario.builder()
                .cedula(data.getCedula())
                .nombre(data.getNombre())
                .email(data.getEmail())
                .password(data.getPassword())
                .telefono(data.getTelefono())
                .edad(data.getEdad())
                .rol(data.getRol())
                .build();
    }

    public UsuarioResponseDto toResponseDto(Usuario usuario) {
        return UsuarioResponseDto.builder()
                .cedula(usuario.getCedula())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .telefono(usuario.getTelefono())
                .edad(usuario.getEdad())
                .rol(usuario.getRol())
                .build();
    }
}