-- V2__datos_prueba.sql
-- Datos de prueba para desarrollo: métricas de ejemplo

-- Usuario de prueba (contraseña: user123)
INSERT INTO usuarios (nombre, email, password_hash, rol)
VALUES (
           'Usuario Demo',
           'user@dashboard.com',
           '$2a$10$TKh8H1.PfQx37YgCzwiKb.KjNyWgaHb9cbcoQgdIVFlYg7B9tDyem',
           'USER'
       );

-- Métricas históricas de ejemplo (últimas 24 horas)
INSERT INTO metricas_eventos (nombre_metrica, valor, unidad, categoria, registrado_en)
SELECT
    metrica,
    ROUND((RANDOM() * 900 + 100)::NUMERIC, 2),
    unidad,
    categoria,
    NOW() - (INTERVAL '1 hour' * generate_series)
FROM (
         VALUES
             ('usuarios_activos',  'usuarios',  'trafico'),
             ('paginas_vistas',    'páginas',   'trafico'),
             ('tiempo_respuesta',  'ms',        'rendimiento'),
             ('errores_por_hora',  'errores',   'rendimiento'),
             ('ventas_del_dia',    'COP',       'negocio')
     ) AS m(metrica, unidad, categoria),
    generate_series(0, 23);