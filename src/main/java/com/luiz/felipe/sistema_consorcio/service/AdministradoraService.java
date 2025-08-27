package com.luiz.felipe.sistema_consorcio.service;

import com.luiz.felipe.sistema_consorcio.entities.Administradora;
import com.luiz.felipe.sistema_consorcio.repository.AdministradoraRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdministradoraService {

    @Autowired
    private AdministradoraRepository administradoraRepository;

    public Administradora salvar(Administradora administradora) {
        return administradoraRepository.save(administradora);
    }

    public List<Administradora> listarTodas() {
        return administradoraRepository.findAll();
    }

    public Optional<Administradora> buscarPorId(Long id) {
        return administradoraRepository.findById(id);
    }

    public void deletar(Long id) {
        administradoraRepository.deleteById(id);
    }

}
