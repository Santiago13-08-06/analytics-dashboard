package com.dashboard.analytics_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginResponseDTO {
    private String token;
    private String nombre;
    private String email;
    private String rol;
    private long expiresIn;
}