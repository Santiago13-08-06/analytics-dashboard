package com.dashboard.analytics_backend.repository;

import com.dashboard.analytics_backend.model.SesionActiva;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SesionActivaRepository extends JpaRepository<SesionActiva, Long> {
    long countByActivaTrue();  // Cuenta sesiones activas → lo que muestra el dashboard
}