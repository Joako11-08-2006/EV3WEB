package com.saborgourmet.app.service;

import com.saborgourmet.app.aop.Auditable;
import com.saborgourmet.app.model.Pedido;
import com.saborgourmet.app.repository.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    public List<Pedido> listar() { return pedidoRepository.findAll(); }

    @Auditable(action = "crear", resource = "Pedido")
    @SuppressWarnings("null")
    public Pedido crear(Pedido p) { return pedidoRepository.save(p); }

    @Auditable(action = "actualizar", resource = "Pedido")
    @SuppressWarnings("null")
    public Pedido actualizar(Pedido p) { return pedidoRepository.save(p); }

    @Auditable(action = "eliminar", resource = "Pedido")
    @SuppressWarnings("null")
    public void eliminar(Long id) { pedidoRepository.deleteById(id); }
}