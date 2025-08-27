package com.luiz.felipe.sistema_consorcio.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Vendedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cpf;

    @ManyToOne
    @JoinColumn(name = "concessionario_id")
    private Concessionario concessionario;

    @OneToMany(mappedBy = "vendedor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cliente> clientes = new ArrayList<>();

    public Vendedor() {}

    public Vendedor(String nome, String cpf, Concessionario concessionario) {
        this.nome = nome;
        this.cpf = cpf;
        this.concessionario = concessionario;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public Concessionario getConcessionario() { return concessionario; }
    public void setConcessionario(Concessionario concessionario) { this.concessionario = concessionario; }

    public List<Cliente> getClientes() { return clientes; }
    public void setClientes(List<Cliente> clientes) { this.clientes = clientes; }
}