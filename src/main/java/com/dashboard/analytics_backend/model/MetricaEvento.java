package com.dashboard.analytics_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "metricas_eventos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MetricaEvento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre_metrica", nullable = false, length = 100)
    private String nombreMetrica;

    @Column(nullable = false, precision = 15, scale = 4)
    private BigDecimal valor;   // BigDecimal para valores monetarios o con decimales exactos

    @Column(length = 30)
    private String unidad;

    @Column(length = 50, nullable = false)
    private String categoria;

    @Column(name = "registrado_en")
    private LocalDateTime registradoEn;

    @ManyToOne(fetch = FetchType.LAZY)   // Muchas métricas → un usuario
    @JoinColumn(name = "usuario_id")     // Columna FK en la tabla
    private Usuario usuario;

    @PrePersist
    public void prePersist() {
        this.registradoEn = LocalDateTime.now();
        if (this.categoria == null) this.categoria = "general";
    }
}