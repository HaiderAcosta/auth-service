# Auth Service

Microservicio REST de autenticación y gestión de usuarios desarrollado con
Spring Boot y arquitectura hexagonal (Ports & Adapters).

## Tecnologías

- Java 17
- Spring Boot 4.x
- Spring Security + JWT (jjwt 0.12.5)
- Spring Data JPA + MySQL 8
- Jakarta Validation
- Lombok
- JUnit 5 + Mockito

## Arquitectura

El proyecto sigue una arquitectura hexagonal, separando el dominio de la infraestructura y evitando que la lógica de negocio dependa directamente de frameworks o tecnologías externas.

```text
src/main/java/com/ecomerce/auth/
│
├── domain/                         Núcleo del negocio sin dependencias de framework
│   ├── model/                      Entidades de dominio
│   ├── gateway/                    Puertos de salida (interfaces)
│   ├── usecase/                    Lógica de negocio
│   └── exception/                  Excepciones de dominio
│
├── application/
│   └── config/                     Wiring manual de casos de uso
│
└── infrastructure/                 Todo lo que depende de tecnología
    ├── entrypoints/                Controladores REST y DTOs
    ├── adapters/jpa/               Implementación de repositorios
    ├── mapper/                     Conversión entre capas
    ├── security/                   JWT filter y servicio
    ├── exception/                  Manejo global de errores
    └── config/                     Seguridad y beans
```

## Requisitos

- Java 17+
- MySQL 8+
- Gradle 8+

## Configuración

1. Crea la base de datos:

```sql
CREATE DATABASE ecommerce_auth_db
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;
```

2. Copia el archivo de entorno:

```bash
cp .env.example .env
```

3. Edita `.env` con tus credenciales:


DB_USERNAME=root
DB_PASSWORD=tu_password
JWT_SECRET=una_clave_larga_y_aleatoria_minimo_32_caracteres
## Ejecutar el proyecto

```bash
.\gradlew.bat bootRun
```

## Ejecutar pruebas

```bash
.\gradlew.bat test
```

## Endpoints

### Autenticación

#### Login
POST /api/v1/auth/login
Body:
```json
{
  "email": "juan@example.com",
  "password": "Password123!"
}
```
Respuesta `200 OK`:
```json
{
  "token": "eyJhbGci...",
  "tipo": "Bearer",
  "usuario": {
    "cedula": "12345678",
    "nombre": "Juan Pérez",
    "email": "juan@example.com",
    "rol": "ROLE_USER"
  }
}
```


### Usuarios

#### Registrar usuario
POST /api/v1/usuarios
Body:
```json
{
  "cedula": "12345678",
  "nombre": "Juan Pérez",
  "email": "juan@example.com",
  "password": "Password123!",
  "telefono": "3001234567",
  "edad": 25,
  "rol": "ROLE_USER"
}
```
Respuesta `201 Created`:
```json
{
  "cedula": "12345678",
  "nombre": "Juan Pérez",
  "email": "juan@example.com",
  "telefono": "3001234567",
  "edad": 25,
  "rol": "ROLE_USER"
}
```


#### Buscar usuario (requiere token)
GET /api/v1/usuarios/{cedula}
Authorization: Bearer eyJhbGci...
Respuesta `200 OK`:
```json
{
  "cedula": "12345678",
  "nombre": "Juan Pérez",
  "email": "juan@example.com",
  "telefono": "3001234567",
  "edad": 25,
  "rol": "ROLE_USER"
}
```


#### Eliminar usuario (requiere token)
DELETE /api/v1/usuarios/{cedula}
Authorization: Bearer eyJhbGci...
Respuesta `204 No Content`

### Errores

```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Error de validación",
  "mensaje": "Hay campos inválidos en la solicitud",
  "detalles": {
    "email": "El email debe tener un formato válido",
    "password": "La contraseña debe tener mínimo 8 caracteres"
  }
}
```


## Roles disponibles

| Rol | Descripción |
|-----|-------------|
| `ROLE_USER` | Usuario comprador |
| `ROLE_VENDEDOR` | Vendedor en la plataforma |
| `ROLE_ADMIN` | Administrador del sistema |

## Autor

**Haider Esmir Acosta Urrego**
- GitHub: [@HaiderAcosta](https://github.com/HaiderAcosta)
- LinkedIn: [Haider Acosta Urrego](https://www.linkedin.com/in/haider-acosta-urrego-134262250/)
