package com.saborgourmet.app.controller;

import com.saborgourmet.app.model.Usuario;
import com.saborgourmet.app.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class UsuariosController {

    private final UsuarioRepository usuarioRepository;

    @GetMapping("/api/usuarios")
    public List<Map<String, Object>> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(u -> {
                    Map<String, Object> m = new java.util.HashMap<>();
                    m.put("username", u.getNombreUsuario());
                    m.put("rol", u.getRol().name());
                    m.put("estado", u.isEstado());
                    return m;
                })
                .collect(Collectors.toList());
    }
}