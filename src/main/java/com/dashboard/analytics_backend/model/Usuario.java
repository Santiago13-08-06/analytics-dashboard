package com.dashboard.analytics_backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import java.time.LocalDateTime;

@Entity                          // Le dice a JPA: "esta clase es una tabla"
@Table(name = "usuarios")        // Nombre exacto de la tabla en PostgreSQL
@Data                            // Lombok: genera getters, setters, toString, equals
@NoArgsConstructor               // Lombok: constructor vacío (requerido por JPA)
@AllArgsConstructor              // Lombok: constructor con todos los campos
@Builder                         // Lombok: patrón Builder para crear objetos fácilmente
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)  // Equivale a BIGSERIAL
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)   // Guarda "USER" o "ADMIN" como texto, no número
    @Column(nullable = false, length = 20)
    private Rol rol;

    @Column(nullable = false)
    private Boolean activo = true;

    @Column(name = "creado_en")
    private LocalDateTime creadoEn;

    @Column(name = "ultimo_acceso")
    private LocalDateTime ultimoAcceso;

    @PrePersist   // Se ejecuta automáticamente ANTES de insertar en la BD
    public void prePersist() {
        this.creadoEn = LocalDateTime.now();
        if (this.activo == null) this.activo = true;
        if (this.rol == null) this.rol = Rol.USER;
    }

    // Enum anidado: los únicos roles válidos
    public enum Rol {
        USER, ADMIN
    }
}