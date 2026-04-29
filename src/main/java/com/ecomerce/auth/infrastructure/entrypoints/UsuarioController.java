package com.ecomerce.auth.infrastructure.entrypoints;

import com.ecomerce.auth.domain.model.Usuario;
import com.ecomerce.auth.domain.usecase.UsuarioUseCase;
import com.ecomerce.auth.infrastructure.entrypoints.dto.UsuarioRequestDto;
import com.ecomerce.auth.infrastructure.entrypoints.dto.UsuarioResponseDto;
import com.ecomerce.auth.infrastructure.mapper.UsuarioMapper;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioUseCase usuarioUseCase;
    private final UsuarioMapper usuarioMapper;

    @PostMapping
    public ResponseEntity<UsuarioResponseDto> registrarUsuario(
            @Valid @RequestBody UsuarioRequestDto requestDto) {

        Usuario usuario = usuarioMapper.toDomain(requestDto);
        Usuario guardado = usuarioUseCase.registrarUsuario(usuario);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(usuarioMapper.toResponseDto(guardado));
    }

    @GetMapping("/{cedula}")
    public ResponseEntity<UsuarioResponseDto> buscarUsuario(
            @PathVariable String cedula) {

        Usuario usuario = usuarioUseCase.buscarUsuario(cedula);
        return ResponseEntity.ok(usuarioMapper.toResponseDto(usuario));
    }

    @DeleteMapping("/{cedula}")
    public ResponseEntity<Void> eliminarUsuario(
            @PathVariable String cedula) {

        usuarioUseCase.eliminarUsuario(cedula);
        return ResponseEntity.noContent().build();
    }
}
