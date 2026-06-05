package com.dashboard.analytics_backend.repository;

import com.dashboard.analytics_backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // JPA genera el SQL automáticamente leyendo el nombre del método:
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
}