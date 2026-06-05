package com.dashboard.analytics_backend.service;

import com.dashboard.analytics_backend.dto.LoginRequestDTO;
import com.dashboard.analytics_backend.dto.LoginResponseDTO;
import com.dashboard.analytics_backend.model.Usuario;
import com.dashboard.analytics_backend.repository.UsuarioRepository;
import com.dashboard.analytics_backend.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponseDTO login(LoginRequestDTO request) {
        Usuario usuario = usuarioRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPasswordHash())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        if (!usuario.getActivo()) {
            throw new RuntimeException("La cuenta está desactivada");
        }

        String token = jwtUtil.generarToken(
                usuario.getEmail(),
                usuario.getRol().name()
        );

        return new LoginResponseDTO(
                token,
                usuario.getNombre(),
                usuario.getEmail(),
                usuario.getRol().name(),
                86400000L
        );
    }
}