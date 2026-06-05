package com.dashboard.analytics_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardResumenDTO {
    private long usuariosActivos;
    private long totalEventos;
    private Map<String, Double> promediosPorCategoria;
    private List<MetricaResponseDTO> ultimasMetricas;
}