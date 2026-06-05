package com.dashboard.analytics_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetricaTiempoRealDTO {
    private long usuariosActivos;
    private double valorActual;
    private String nombreMetrica;
    private LocalDateTime timestamp;
}