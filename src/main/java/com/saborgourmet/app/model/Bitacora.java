package com.saborgourmet.app.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Bitacora {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @Column(nullable = false)
    private String accion; // crear, actualizar, eliminar

    @Column(nullable = false)
    private String recurso; // entidad o ruta afectada

    @Column(nullable = false)
    private LocalDateTime fechaHora;
}