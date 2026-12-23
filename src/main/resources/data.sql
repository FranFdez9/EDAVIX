
INSERT INTO obra (nombre, direccion, descripcion, fecha_inicio, fecha_fin, estado)
VALUES
    ('Reforma edificio Alixar', 'Castilleja de la Cuesta', 'Reforma integral del edificio', '2026-01-15', '2026-12-15', 'En curso'),
    ('Construccion viviendas', 'Sevilla', 'Construccion de viviendas nuevas', '2026-03-01', '2027-03-01', 'En curso'),
    ('Rehabilitacion de oficinas', 'Pilas', 'Mejora de instalaciones y oficinas', '2025-09-01', '2026-06-30', 'Finalizada');

INSERT INTO aviso (tipo, mensaje, fecha, leido, id_obra)
VALUES
    ('Incidencia', 'Retraso en la entrega de materiales', NOW(), FALSE, 1),
    ('Informacion', 'Se ha completado la primera fase', NOW(), TRUE, 1),
    ('Urgente', 'Problema con la instalacion electrica', NOW(), FALSE, 2),
    ('Informacion', 'La obra ha sido finalizada', NOW(), TRUE, 3);


-- =========================================================
-- SEGURIDAD: roles y usuarios (autenticación JDBC - UD05-3)
-- Inserta si no existe (ignora duplicados por UNIQUE o id)
-- =========================================================

INSERT IGNORE INTO roles (id, nombre, nombre_visible, descripcion)
VALUES
    (1, 'ROLE_ADMINISTRADOR', 'Administrador', 'Acceso total a la aplicación'),
    (2, 'ROLE_ENCARGADO', 'Encargado', 'Gestión de obras y avisos');

-- Todos los usuarios tienen la contraseña: password (cifrada en BCrypt)
INSERT IGNORE INTO usuario (
    id_usuario, email, nombre, password_hash, active, account_non_locked,
    last_password_change, password_expires_at, failed_login_attempts,
    email_verified, must_change_password
) VALUES
    (1, 'admin@app.local', 'Administrador', '$2a$12$HnF3pSI.kpCNujmMgcQDA.fbGt2TFPbmMDH.rT4wUKLvOKEzsvlTC', TRUE, TRUE, NOW(), DATE_ADD(NOW(), INTERVAL 3 MONTH), 0, TRUE, FALSE),
    (2, 'jdoe@app.local', 'John Doe', '$2a$12$HnF3pSI.kpCNujmMgcQDA.fbGt2TFPbmMDH.rT4wUKLvOKEzsvlTC', TRUE, TRUE, NOW(), DATE_ADD(NOW(), INTERVAL 3 MONTH), 1, FALSE, FALSE),
    (3, 'maria@app.local', 'María', '$2a$12$HnF3pSI.kpCNujmMgcQDA.fbGt2TFPbmMDH.rT4wUKLvOKEzsvlTC', TRUE, TRUE, NOW(), DATE_ADD(NOW(), INTERVAL 3 MONTH), 0, TRUE, TRUE),
    (4, 'blockeduser@app.local', 'Usuario bloqueado', '$2a$12$HnF3pSI.kpCNujmMgcQDA.fbGt2TFPbmMDH.rT4wUKLvOKEzsvlTC', FALSE, FALSE, NOW(), DATE_ADD(NOW(), INTERVAL 3 MONTH), 5, FALSE, FALSE);

INSERT IGNORE INTO usuario_roles (usuario_id, rol_id)
VALUES
    (1, 1),
    (1, 2),
    (2, 2),
    (3, 2);
