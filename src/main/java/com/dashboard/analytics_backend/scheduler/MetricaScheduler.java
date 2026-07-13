package com.dashboard.analytics_backend.scheduler;

import com.dashboard.analytics_backend.dto.MetricaTiempoRealDTO;
import com.dashboard.analytics_backend.model.MetricaEvento;
import com.dashboard.analytics_backend.repository.MetricaEventoRepository;
import com.dashboard.analytics_backend.repository.SesionActivaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Random;

@Slf4j
@Component
@EnableScheduling
@RequiredArgsConstructor
public class MetricaScheduler {

    private final SimpMessagingTemplate messagingTemplate;
    private final MetricaEventoRepository metricaEventoRepository;
    private final SesionActivaRepository sesionActivaRepository;

    private final Random random = new Random();

    // Estos son los datos de cada métrica simulada: nombre, unidad y categoría
    // Ajusta los nombres si en tu V2__datos_prueba.sql usaste nombres distintos
    private static final List<String[]> METRICAS = List.of(
            new String[]{"Ventas del día",      "COP",  "ventas"},
            new String[]{"Usuarios conectados", "u",    "usuarios"},
            new String[]{"CPU utilizado",       "%",    "rendimiento"},
            new String[]{"Errores detectados",  "u",    "errores"},
            new String[]{"Tráfico web",         "req/s","trafico"}
    );

    @Scheduled(fixedRate = 5000) // Se ejecuta cada 5 segundos
    public void enviarMetricaEnTiempoReal() {

        // 1. Elegir una métrica aleatoria del listado
        String[] metricaElegida = METRICAS.get(random.nextInt(METRICAS.size()));
        String nombre    = metricaElegida[0];
        String unidad    = metricaElegida[1];
        String categoria = metricaElegida[2];

        // 2. Generar un valor simulado entre 10.00 y 500.00
        //    BigDecimal con escala 4 para coincidir con la columna (precision=15, scale=4)
        BigDecimal valor = BigDecimal.valueOf(10 + random.nextDouble() * 490)
                .setScale(4, RoundingMode.HALF_UP);

        // 3. Guardar en PostgreSQL usando el patrón Builder de Lombok
        //    No asignamos usuario — estas métricas son del sistema, no de un usuario
        MetricaEvento guardada = metricaEventoRepository.save(
                MetricaEvento.builder()
                        .nombreMetrica(nombre)
                        .valor(valor)
                        .unidad(unidad)
                        .categoria(categoria)
                        // registradoEn lo asigna @PrePersist automáticamente
                        .build()
        );

        // 4. Consultar cuántas sesiones están activas ahora mismo
        //    countByActivaTrue() ya está definido en tu SesionActivaRepository
        long sesionesActivas = sesionActivaRepository.countByActivaTrue();

        // 5. Construir el DTO que viajará por WebSocket (nunca enviar la entidad directa)
        //    Razones: evita exponer campos internos, controla la serialización JSON,
        //    y desacopla el modelo de BD del contrato de la API
        MetricaTiempoRealDTO dto = new MetricaTiempoRealDTO(
                sesionesActivas,              // usuariosActivos
                guardada.getValor().doubleValue(), // valorActual
                guardada.getNombreMetrica(),   // nombreMetrica
                guardada.getRegistradoEn()     // timestamp
        );

        // 6. Transmitir a todos los clientes Angular suscritos a /topic/metricas
        messagingTemplate.convertAndSend("/topic/metricas", dto);

        log.info("WebSocket → categoría: {} | valor: {} {} | sesiones: {}",
                categoria, valor, unidad, sesionesActivas);
    }
}