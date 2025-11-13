package com.saborgourmet.app.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "plato")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Plato {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Enumerated(EnumType.STRING)
    private Tipo tipo; // entrada, fondo, postre, bebida

    @Column(nullable = false)
    private BigDecimal precio;

    private String descripcion;

    @Builder.Default
    @Column(nullable = false)
    private boolean estado = true; // activo/inactivo

    public enum Tipo { ENTRADA, FONDO, POSTRE, BEBIDA }
}