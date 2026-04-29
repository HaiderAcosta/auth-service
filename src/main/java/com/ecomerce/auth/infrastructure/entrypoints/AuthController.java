package com.ecomerce.auth.infrastructure.entrypoints;

import com.ecomerce.auth.domain.model.Usuario;
import com.ecomerce.auth.domain.usecase.UsuarioUseCase;
import com.ecomerce.auth.infrastructure.entrypoints.dto.LoginRequestDto;
import com.ecomerce.auth.infrastructure.entrypoints.dto.LoginResponseDto;
import com.ecomerce.auth.infrastructure.mapper.UsuarioMapper;
import com.ecomerce.auth.infrastructure.security.JwtService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UsuarioUseCase usuarioUseCase;
    private final UsuarioMapper usuarioMapper;
    private final JwtService jwtService;

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
            @Valid @RequestBody LoginRequestDto requestDto) {

        Usuario usuario = usuarioUseCase.login(
                requestDto.getEmail(),
                requestDto.getPassword()
        );

        String token = jwtService.generarToken(usuario);

        LoginResponseDto response = LoginResponseDto.builder()
                .token(token)
                .tipo("Bearer")
                .usuario(usuarioMapper.toResponseDto(usuario))
                .build();

        return ResponseEntity.ok(response);
    }
}
