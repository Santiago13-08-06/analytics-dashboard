package com.dashboard.analytics_backend.controller;

import com.dashboard.analytics_backend.dto.DashboardResumenDTO;
import com.dashboard.analytics_backend.service.MetricaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/metricas")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class MetricaController {

    private final MetricaService metricaService;

    @GetMapping("/resumen")
    public ResponseEntity<DashboardResumenDTO> obtenerResumen() {
        return ResponseEntity.ok(metricaService.obtenerResumen());
    }
}