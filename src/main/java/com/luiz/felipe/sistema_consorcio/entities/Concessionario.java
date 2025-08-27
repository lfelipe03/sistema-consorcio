package com.luiz.felipe.sistema_consorcio.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Concessionario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cnpj;

    @ManyToOne
    @JoinColumn(name = "administradora_id")
    private Administradora administradora;

    @OneToMany(mappedBy = "concessionario", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Vendedor> vendedores = new ArrayList<>();

    public Concessionario() {}

    public Concessionario(String nome, String cnpj, Administradora administradora) {
        this.nome = nome;
        this.cnpj = cnpj;
        this.administradora = administradora;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCnpj() { return cnpj; }
    public void setCnpj(String cnpj) { this.cnpj = cnpj; }

    public Administradora getAdministradora() { return administradora; }
    public void setAdministradora(Administradora administradora) { this.administradora = administradora; }

    public List<Vendedor> getVendedores() { return vendedores; }
    public void setVendedores(List<Vendedor> vendedores) { this.vendedores = vendedores; }
}
