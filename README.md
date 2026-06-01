# Dashboard Analítico en Tiempo Real

Aplicación web full-stack para visualización de métricas en tiempo real.
Proyecto de portafolio que demuestra competencias en desarrollo empresarial con Java y Angular.

## Stack tecnológico

| Capa | Tecnología | Versión |
|------|-----------|---------|
| Backend | Java + Spring Boot | 3.5.14 |
| Frontend | Angular + TypeScript | 17+ |
| Base de datos | PostgreSQL | 18 |
| Seguridad | Spring Security + JWT | 6.5.10 |
| Migraciones BD | Flyway | 11.7.2 |

## Arquitectura

El sistema sigue una arquitectura de tres capas separadas con comunicación
REST para datos históricos y WebSocket (STOMP) para actualizaciones en tiempo real.

## Cómo ejecutar el proyecto

### Requisitos
- Java 17+
- Maven
- PostgreSQL 15+
- Node.js 18+ y Angular CLI (para el frontend)

### Base de datos
```sql
CREATE DATABASE analytics_dashboard;
CREATE USER dashboard_user WITH PASSWORD 'dashboard123';
GRANT ALL PRIVILEGES ON DATABASE analytics_dashboard TO dashboard_user;
```

### Backend
```bash
./mvnw spring-boot:run
```
El servidor arranca en http://localhost:8080
Flyway crea las tablas automáticamente al primer arranque.

## Endpoints principales

| Método | Ruta | Descripción | Autenticación |
|--------|------|-------------|---------------|
| POST | /api/auth/login | Iniciar sesión | Pública |
| GET | /api/metricas/resumen | Resumen del dashboard | JWT requerido |
| WS | /ws | Conexión WebSocket | Pública |

## Credenciales de prueba

| Usuario | Email | Contraseña | Rol |
|---------|-------|-----------|-----|
| Administrador | admin@dashboard.com | admin123 | ADMIN |
| Usuario Demo | user@dashboard.com | user123 | USER |

## Estado del desarrollo

- [x] Paso 1 — Configuración del proyecto
- [x] Paso 2 — Modelo de datos y migraciones Flyway
- [ ] Paso 3 — Controllers, Services y JWT
- [ ] Paso 4 — WebSocket en tiempo real
- [ ] Paso 5 — Frontend Angular
- [ ] Paso 6 — Despliegue