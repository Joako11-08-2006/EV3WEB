package com.saborgourmet.app.repository;

import com.saborgourmet.app.model.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsumoRepository extends JpaRepository<Insumo, Long> {}