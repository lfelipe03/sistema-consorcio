package com.luiz.felipe.sistema_consorcio.repository;

import com.luiz.felipe.sistema_consorcio.entities.Concessionario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ConcessionarioRepository extends JpaRepository<Concessionario, Long> {
}
