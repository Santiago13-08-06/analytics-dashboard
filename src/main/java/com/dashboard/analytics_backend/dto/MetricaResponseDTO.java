package com.dashboard.analytics_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MetricaResponseDTO {
    private Long id;
    private String nombreMetrica;
    private BigDecimal valor;
    private String unidad;
    private String categoria;
    private LocalDateTime registradoEn;
}