-- V1__crear_tablas_iniciales.sql
-- Migración inicial: crea las tres tablas base del dashboard

-- ── Tabla de usuarios ────────────────────────────────────────────────
CREATE TABLE usuarios (
                          id            BIGSERIAL PRIMARY KEY,
                          nombre        VARCHAR(100)        NOT NULL,
                          email         VARCHAR(150)        NOT NULL UNIQUE,
                          password_hash TEXT                NOT NULL,
                          rol           VARCHAR(20)         NOT NULL DEFAULT 'USER'
                              CHECK (rol IN ('USER', 'ADMIN')),
                          activo        BOOLEAN             NOT NULL DEFAULT TRUE,
                          creado_en     TIMESTAMPTZ         NOT NULL DEFAULT NOW(),
                          ultimo_acceso TIMESTAMPTZ
);

-- ── Tabla de eventos de métricas ─────────────────────────────────────
CREATE TABLE metricas_eventos (
                                  id              BIGSERIAL PRIMARY KEY,
                                  nombre_metrica  VARCHAR(100)    NOT NULL,
                                  valor           DECIMAL(15, 4)  NOT NULL,
                                  unidad          VARCHAR(30),
                                  categoria       VARCHAR(50)     NOT NULL DEFAULT 'general',
                                  registrado_en   TIMESTAMPTZ     NOT NULL DEFAULT NOW(),
                                  usuario_id      BIGINT          REFERENCES usuarios(id) ON DELETE SET NULL
);

-- ── Tabla de sesiones activas ─────────────────────────────────────────
CREATE TABLE sesiones_activas (
                                  id            BIGSERIAL PRIMARY KEY,
                                  usuario_id    BIGINT      NOT NULL REFERENCES usuarios(id) ON DELETE CASCADE,
                                  ip_address    VARCHAR(45),
                                  inicio_sesion TIMESTAMPTZ NOT NULL DEFAULT NOW(),
                                  activa        BOOLEAN     NOT NULL DEFAULT TRUE
);

-- ── Índices para mejorar el rendimiento de las consultas ──────────────
CREATE INDEX idx_metricas_categoria    ON metricas_eventos(categoria);
CREATE INDEX idx_metricas_registrado   ON metricas_eventos(registrado_en DESC);
CREATE INDEX idx_sesiones_usuario      ON sesiones_activas(usuario_id);
CREATE INDEX idx_sesiones_activa       ON sesiones_activas(activa);

-- ── Datos iniciales: usuario administrador ────────────────────────────
-- Contraseña: admin123 (hasheada con BCrypt)
INSERT INTO usuarios (nombre, email, password_hash, rol)
VALUES (
           'Administrador',
           'admin@dashboard.com',
           '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lh1y',
           'ADMIN'
       );