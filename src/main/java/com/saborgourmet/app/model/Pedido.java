package com.saborgourmet.app.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "pedido")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente; // opcional

    @ManyToOne
    @JoinColumn(name = "mesa_id")
    private Mesa mesa;

    @Builder.Default
    @Column(nullable = false)
    private LocalDateTime fechaHora = LocalDateTime.now();

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(nullable = false)
    private Estado estado = Estado.PENDIENTE;

    public enum Estado { PENDIENTE, EN_PREPARACION, SERVIDO, CERRADO }
}