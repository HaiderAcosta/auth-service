package com.ecomerce.auth.usecase;

import com.ecomerce.auth.domain.exception.UsuarioAlreadyExistsException;
import com.ecomerce.auth.domain.exception.UsuarioNotFoundException;
import com.ecomerce.auth.domain.exception.CredencialesInvalidasException;
import com.ecomerce.auth.domain.gateway.PasswordService;
import com.ecomerce.auth.domain.gateway.UsuarioGateway;
import com.ecomerce.auth.domain.model.Usuario;
import com.ecomerce.auth.domain.usecase.UsuarioUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioUseCaseTest {

    @Mock
    private UsuarioGateway usuarioGateway;

    @Mock
    private PasswordService passwordService;

    @InjectMocks
    private UsuarioUseCase usuarioUseCase;

    private Usuario usuarioBase;

    @BeforeEach
    void setUp() {
        usuarioBase = Usuario.builder()
                .cedula("12345678")
                .nombre("Juan Pérez")
                .email("juan@example.com")
                .password("Password123!")
                .telefono("3001234567")
                .edad(25)
                .rol("ROLE_USER")
                .build();
    }

    // ───────────────────────────────────────────
    // REGISTRAR USUARIO
    // ───────────────────────────────────────────

    @Test
    @DisplayName("Debe registrar un usuario cuando el email no existe")
    void debeRegistrarUsuarioExitosamente() {
        when(usuarioGateway.existePorEmail(usuarioBase.getEmail()))
                .thenReturn(false);
        when(passwordService.encriptar(anyString()))
                .thenReturn("$2a$10$hashedPassword");
        when(usuarioGateway.guardarUsuario(any(Usuario.class)))
                .thenReturn(usuarioBase);

        Usuario resultado = usuarioUseCase.registrarUsuario(usuarioBase);

        assertThat(resultado).isNotNull();
        assertThat(resultado.getCedula()).isEqualTo("12345678");
        assertThat(resultado.getEmail()).isEqualTo("juan@example.com");
        verify(usuarioGateway).guardarUsuario(any(Usuario.class));
        verify(passwordService).encriptar(anyString());
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el email ya está registrado")
    void debeLanzarExcepcionCuandoEmailYaExiste() {
        when(usuarioGateway.existePorEmail(usuarioBase.getEmail()))
                .thenReturn(true);

        assertThatThrownBy(() -> usuarioUseCase.registrarUsuario(usuarioBase))
                .isInstanceOf(UsuarioAlreadyExistsException.class)
                .hasMessageContaining("juan@example.com");

        verify(usuarioGateway, never()).guardarUsuario(any());
        verify(passwordService, never()).encriptar(anyString());
    }

    // ───────────────────────────────────────────
    // BUSCAR USUARIO
    // ───────────────────────────────────────────

    @Test
    @DisplayName("Debe retornar el usuario cuando la cédula existe")
    void debeRetornarUsuarioCuandoCedulaExiste() {
        when(usuarioGateway.buscarPorCedula("12345678"))
                .thenReturn(Optional.of(usuarioBase));

        Usuario resultado = usuarioUseCase.buscarUsuario("12345678");

        assertThat(resultado).isNotNull();
        assertThat(resultado.getNombre()).isEqualTo("Juan Pérez");
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando la cédula no existe")
    void debeLanzarExcepcionCuandoCedulaNoExiste() {
        when(usuarioGateway.buscarPorCedula("99999999"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioUseCase.buscarUsuario("99999999"))
                .isInstanceOf(UsuarioNotFoundException.class)
                .hasMessageContaining("99999999");
    }

    // ───────────────────────────────────────────
    // LOGIN
    // ───────────────────────────────────────────

    @Test
    @DisplayName("Debe retornar el usuario cuando las credenciales son correctas")
    void debeRetornarUsuarioCuandoCredencialesCorrectas() {
        when(usuarioGateway.buscarPorEmail("juan@example.com"))
                .thenReturn(Optional.of(usuarioBase));
        when(passwordService.coincide("Password123!", usuarioBase.getPassword()))
                .thenReturn(true);

        Usuario resultado = usuarioUseCase.login("juan@example.com", "Password123!");

        assertThat(resultado).isNotNull();
        assertThat(resultado.getEmail()).isEqualTo("juan@example.com");
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando el email no existe en login")
    void debeLanzarExcepcionCuandoEmailNoExisteEnLogin() {
        when(usuarioGateway.buscarPorEmail("noexiste@example.com"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() ->
                usuarioUseCase.login("noexiste@example.com", "cualquier"))
                .isInstanceOf(CredencialesInvalidasException.class);
    }

    @Test
    @DisplayName("Debe lanzar excepción cuando la contraseña es incorrecta")
    void debeLanzarExcepcionCuandoPasswordIncorrecta() {
        when(usuarioGateway.buscarPorEmail("juan@example.com"))
                .thenReturn(Optional.of(usuarioBase));
        when(passwordService.coincide("passwordMal", usuarioBase.getPassword()))
                .thenReturn(false);

        assertThatThrownBy(() ->
                usuarioUseCase.login("juan@example.com", "passwordMal"))
                .isInstanceOf(CredencialesInvalidasException.class);
    }

    // ───────────────────────────────────────────
    // ELIMINAR USUARIO
    // ───────────────────────────────────────────

    @Test
    @DisplayName("Debe eliminar el usuario cuando la cédula existe")
    void debeEliminarUsuarioCuandoExiste() {
        when(usuarioGateway.buscarPorCedula("12345678"))
                .thenReturn(Optional.of(usuarioBase));

        usuarioUseCase.eliminarUsuario("12345678");

        verify(usuarioGateway).eliminarUsuario("12345678");
    }

    @Test
    @DisplayName("Debe lanzar excepción al eliminar si la cédula no existe")
    void debeLanzarExcepcionAlEliminarCuandoNoExiste() {
        when(usuarioGateway.buscarPorCedula("99999999"))
                .thenReturn(Optional.empty());

        assertThatThrownBy(() -> usuarioUseCase.eliminarUsuario("99999999"))
                .isInstanceOf(UsuarioNotFoundException.class);

        verify(usuarioGateway, never()).eliminarUsuario(any());
    }
}