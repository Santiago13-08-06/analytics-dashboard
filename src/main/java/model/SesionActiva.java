package com.dashboard.analytics_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDateTime;

@Entity
@Table(name = "sesiones_activas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SesionActiva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @Column(name = "ip_address", length = 45)
    private String ipAddress;

    @Column(name = "inicio_sesion")
    private LocalDateTime inicioSesion;

    @Column(nullable = false)
    private Boolean activa = true;

    @PrePersist
    public void prePersist() {
        this.inicioSesion = LocalDateTime.now();
        if (this.activa == null) this.activa = true;
    }
}