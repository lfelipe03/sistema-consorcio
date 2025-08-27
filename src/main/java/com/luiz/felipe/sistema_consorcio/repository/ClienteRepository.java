package com.luiz.felipe.sistema_consorcio.repository;

import com.luiz.felipe.sistema_consorcio.entities.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
