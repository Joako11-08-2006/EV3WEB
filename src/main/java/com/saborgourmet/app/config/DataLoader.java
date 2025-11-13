package com.saborgourmet.app.config;

import com.saborgourmet.app.model.Usuario;
import com.saborgourmet.app.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DataLoader {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    @SuppressWarnings("null")
    CommandLineRunner initUsers() {
        return args -> {
            if (usuarioRepository.count() == 0) {
                usuarioRepository.save(Usuario.builder()
                        .nombreUsuario("admin")
                        .contrasena(passwordEncoder.encode("admin123"))
                        .rol(Usuario.Rol.ADMIN)
                        .estado(true)
                        .build());
                usuarioRepository.save(Usuario.builder()
                        .nombreUsuario("mozo")
                        .contrasena(passwordEncoder.encode("mozo123"))
                        .rol(Usuario.Rol.MOZO)
                        .estado(true)
                        .build());
                usuarioRepository.save(Usuario.builder()
                        .nombreUsuario("cocinero")
                        .contrasena(passwordEncoder.encode("cocina123"))
                        .rol(Usuario.Rol.COCINERO)
                        .estado(true)
                        .build());
                usuarioRepository.save(Usuario.builder()
                        .nombreUsuario("cajero")
                        .contrasena(passwordEncoder.encode("cajero123"))
                        .rol(Usuario.Rol.CAJERO)
                        .estado(true)
                        .build());
            }
        };    
    }
}