package com.saborgourmet.app.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cliente")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(length = 12)
    private String dni;

    private String nombres;
    private String apellidos;
    private String telefono;
    private String correo;

    @Builder.Default
    @Column(nullable = false)
    private boolean estado = true; // activo/inactivo
}