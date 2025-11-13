package com.saborgourmet.app.service;

import com.saborgourmet.app.aop.Auditable;
import com.saborgourmet.app.model.Mesa;
import com.saborgourmet.app.repository.MesaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MesaService {
    private final MesaRepository mesaRepository;

    public List<Mesa> listar() { return mesaRepository.findAll(); }

    @Auditable(action = "crear", resource = "Mesa")
    @SuppressWarnings("null")
    public Mesa crear(Mesa m) { return mesaRepository.save(m); }

    @Auditable(action = "actualizar", resource = "Mesa")
    @SuppressWarnings("null")
    public Mesa actualizar(Mesa m) { return mesaRepository.save(m); }

    @Auditable(action = "eliminar", resource = "Mesa")
    @SuppressWarnings("null")
    public void eliminar(Long id) { mesaRepository.deleteById(id); }
}