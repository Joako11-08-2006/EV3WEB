package com.saborgourmet.app.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "insumo")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Insumo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    private String unidadMedida;

    @Builder.Default
    @Column(nullable = false)
    private Double stock = 0.0;

    @Builder.Default
    @Column(nullable = false)
    private Double stockMinimo = 0.0;

    private Double precioCompra;

    @Builder.Default
    @Column(nullable = false)
    private boolean estado = true;
}