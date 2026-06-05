package com.dashboard.analytics_backend.service;

import com.dashboard.analytics_backend.dto.DashboardResumenDTO;
import com.dashboard.analytics_backend.dto.MetricaResponseDTO;
import com.dashboard.analytics_backend.dto.MetricaTiempoRealDTO;
import com.dashboard.analytics_backend.model.MetricaEvento;
import com.dashboard.analytics_backend.repository.MetricaEventoRepository;
import com.dashboard.analytics_backend.repository.SesionActivaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MetricaService {

    private final MetricaEventoRepository metricaRepo;
    private final SesionActivaRepository sesionRepo;

    @Transactional(readOnly = true)
    public DashboardResumenDTO obtenerResumen() {
        long sesionesActivas = sesionRepo.countByActivaTrue();
        long totalEventos = metricaRepo.count();

        Map<String, Double> promedios = metricaRepo.obtenerPromediosPorCategoria()
                .stream()
                .collect(Collectors.toMap(
                        row -> (String) row[0],
                        row -> ((Number) row[1]).doubleValue()
                ));

        List<MetricaResponseDTO> ultimas = metricaRepo
                .findAll()
                .stream()
                .sorted(Comparator.comparing(MetricaEvento::getRegistradoEn).reversed())
                .limit(10)
                .map(this::toDTO)
                .collect(Collectors.toList());

        return new DashboardResumenDTO(sesionesActivas, totalEventos, promedios, ultimas);
    }

    public MetricaTiempoRealDTO generarSnapshotTiempoReal() {
        long activos = sesionRepo.countByActivaTrue();
        double valor = 50 + Math.random() * 200;
        return new MetricaTiempoRealDTO(activos, valor, "usuarios_activos", LocalDateTime.now());
    }

    private MetricaResponseDTO toDTO(MetricaEvento m) {
        return new MetricaResponseDTO(
                m.getId(), m.getNombreMetrica(), m.getValor(),
                m.getUnidad(), m.getCategoria(), m.getRegistradoEn()
        );
    }
}