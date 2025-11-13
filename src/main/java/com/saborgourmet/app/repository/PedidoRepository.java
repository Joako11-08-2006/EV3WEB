package com.saborgourmet.app.repository;

import com.saborgourmet.app.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {}