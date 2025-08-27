package com.luiz.felipe.sistema_consorcio.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Administradora {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cnpj;

    @OneToMany(mappedBy = "administradora", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Concessionario> concessionarios = new ArrayList<>();

    public Administradora() {}

    public Administradora(String nome, String cnpj, List<Concessionario> concessionarios) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.concessionarios = concessionarios;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public List<Concessionario> getConcessionarios() { return concessionarios; }
    public void setConcessionarios(List<Concessionario> concessionarios) { this.concessionarios = concessionarios; }
}
