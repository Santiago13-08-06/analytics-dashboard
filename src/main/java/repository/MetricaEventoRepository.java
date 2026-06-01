package com.dashboard.analytics_backend.repository;

import com.dashboard.analytics_backend.model.MetricaEvento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface MetricaEventoRepository extends JpaRepository<MetricaEvento, Long> {

    List<MetricaEvento> findByCategoriaOrderByRegistradoEnDesc(String categoria);

    // Query JPQL personalizada para obtener el promedio por categoría
    @Query("SELECT m.categoria, AVG(m.valor) FROM MetricaEvento m GROUP BY m.categoria")
    List<Object[]> obtenerPromediosPorCategoria();
}