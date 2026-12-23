
DROP TABLE IF EXISTS aviso;
DROP TABLE IF EXISTS obra;

CREATE TABLE obra (
                      id_obra BIGINT AUTO_INCREMENT PRIMARY KEY,
                      nombre VARCHAR(100) NOT NULL,
                      direccion VARCHAR(200) NOT NULL,
                      descripcion TEXT,
                      fecha_inicio DATE NOT NULL,
                      fecha_fin DATE,
                      estado VARCHAR(30) NOT NULL
);

CREATE TABLE aviso (
                       id_aviso BIGINT AUTO_INCREMENT PRIMARY KEY,
                       tipo VARCHAR(50) NOT NULL,
                       mensaje VARCHAR(500) NOT NULL,
                       fecha DATETIME NOT NULL,
                       leido BOOLEAN NOT NULL DEFAULT FALSE,
                       id_obra BIGINT NOT NULL,

                       CONSTRAINT fk_aviso_obra
                           FOREIGN KEY (id_obra)
                               REFERENCES obra(id_obra)
);


-- =========================================================
-- SEGURIDAD: usuarios y roles (autenticación JDBC - UD05-3)
-- =========================================================

CREATE TABLE IF NOT EXISTS roles (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       -- Nombre técnico: ROLE_ADMINISTRADOR, ROLE_ENCARGADO...
                       nombre VARCHAR(50) NOT NULL UNIQUE,
                       -- Nombre legible para la interfaz
                       nombre_visible VARCHAR(100) NOT NULL,
                       descripcion VARCHAR(255) NULL
);

CREATE TABLE IF NOT EXISTS usuario (
                       id_usuario BIGINT AUTO_INCREMENT PRIMARY KEY,
                       email VARCHAR(100) NOT NULL UNIQUE,
                       nombre VARCHAR(100) NOT NULL,
                       password_hash VARCHAR(500) NOT NULL,
                       active BOOLEAN NOT NULL DEFAULT TRUE,
                       account_non_locked BOOLEAN NOT NULL DEFAULT TRUE,
                       last_password_change DATETIME NULL,
                       password_expires_at DATETIME NULL,
                       failed_login_attempts INT NOT NULL DEFAULT 0,
                       email_verified BOOLEAN NOT NULL DEFAULT FALSE,
                       must_change_password BOOLEAN NOT NULL DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS usuario_roles (
                       usuario_id BIGINT NOT NULL,
                       rol_id BIGINT NOT NULL,
                       PRIMARY KEY (usuario_id, rol_id),

                       CONSTRAINT fk_usuario_roles_usuario
                           FOREIGN KEY (usuario_id)
                               REFERENCES usuario(id_usuario),
                       CONSTRAINT fk_usuario_roles_rol
                           FOREIGN KEY (rol_id)
                               REFERENCES roles(id)
);

-- Tabla para gestionar tokens de recuperación de contraseña (flujo "forgot password")
-- Objetivo: permitir resetear la contraseña de forma segura sin almacenar el token en claro.
CREATE TABLE IF NOT EXISTS password_reset_tokens (
                       -- Clave primaria autoincremental. Identificador interno del registro de token.
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       -- Usuario al que pertenece el token (un usuario puede generar varios tokens a lo largo del tiempo).
                       user_id BIGINT NOT NULL,
                       -- Hash del token (NO el token en claro): SHA-256 en hexadecimal (64 chars).
                       token_hash VARCHAR(64) NOT NULL,
                       -- Momento exacto de caducidad del token (TTL).
                       expires_at DATETIME NOT NULL,
                       -- Momento en el que el token se consume (one-time token). Si used_at != NULL => token ya usado.
                       used_at DATETIME NULL,
                       -- Momento de creación del token (auditoría).
                       created_at DATETIME NOT NULL,
                       -- IP desde la que se solicitó el reset. VARCHAR(45) cubre IPv4 e IPv6.
                       request_ip VARCHAR(45) NULL,
                       -- User-Agent del cliente que solicitó el reset.
                       user_agent VARCHAR(255) NULL,
                       -- Clave foránea: no puede haber tokens sin usuario existente.
                       CONSTRAINT fk_prt_user FOREIGN KEY (user_id) REFERENCES usuario(id_usuario),
                       -- Índices para invalidar tokens de un usuario, validar por hash y limpiar caducados.
                       INDEX idx_prt_user_id (user_id),
                       INDEX idx_prt_token_hash (token_hash),
                       INDEX idx_prt_expires_at (expires_at)
);
