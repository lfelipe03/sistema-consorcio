package com.luiz.felipe.sistema_consorcio.controller;

import com.luiz.felipe.sistema_consorcio.entities.Administradora;
import com.luiz.felipe.sistema_consorcio.service.AdministradoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/administradora")
public class AdministradoraController {

    @Autowired
    private AdministradoraService administradoraService;

    @PostMapping
    public ResponseEntity<Administradora> criar (@RequestBody Administradora administradora) {
        return ResponseEntity.ok(administradoraService.salvar(administradora));
    }

    @GetMapping
    public ResponseEntity<List<Administradora>> listar() {
        return ResponseEntity.ok(administradoraService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Administradora> buscarPorId(@PathVariable Long id) {
        return administradoraService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar (@PathVariable Long id) {
        administradoraService.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
