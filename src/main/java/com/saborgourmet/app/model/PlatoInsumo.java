package com.saborgourmet.app.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "plato_insumo")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class PlatoInsumo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "plato_id")
    private Plato plato;

    @ManyToOne(optional = false)
    @JoinColumn(name = "insumo_id")
    private Insumo insumo;

    @Column(nullable = false)
    private Double cantidadUsada;
}