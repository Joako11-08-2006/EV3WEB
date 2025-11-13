package com.saborgourmet.app.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "mesa")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Mesa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private Integer numero;

    private Integer capacidad;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(nullable = false)
    private Estado estado = Estado.DISPONIBLE;

    public enum Estado { DISPONIBLE, OCUPADA, RESERVADA, MANTENIMIENTO }
}