package com.luiz.felipe.sistema_consorcio.entities;

import com.luiz.felipe.sistema_consorcio.enums.FaixaPlano;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Plano {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String codigoGrupo;
    private BigDecimal valorCredito;
    private Integer prazoMeses;
    private BigDecimal valorParcela;

    @Enumerated(EnumType.STRING)
    private FaixaPlano faixaPlano;

    @OneToMany(mappedBy = "plano", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Cliente> clientes = new ArrayList<>();

    public Plano() {}

    public Plano(String nome, String codigoGrupo, BigDecimal valorCredito,
                 Integer prazoMeses, BigDecimal valorParcela, FaixaPlano faixaPlano) {
        this.nome = nome;
        this.codigoGrupo = codigoGrupo;
        this.valorCredito = valorCredito;
        this.prazoMeses = prazoMeses;
        this.valorParcela = valorParcela;
        this.faixaPlano = faixaPlano;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCodigoGrupo() { return codigoGrupo; }
    public void setCodigoGrupo(String codigoGrupo) { this.codigoGrupo = codigoGrupo; }

    public BigDecimal getValorCredito() { return valorCredito; }
    public void setValorCredito(BigDecimal valorCredito) { this.valorCredito = valorCredito; }

    public Integer getPrazoMeses() { return prazoMeses; }
    public void setPrazoMeses(Integer prazoMeses) { this.prazoMeses = prazoMeses; }

    public BigDecimal getValorParcela() { return valorParcela; }
    public void setValorParcela(BigDecimal valorParcela) { this.valorParcela = valorParcela; }

    public FaixaPlano getFaixaPlano() { return faixaPlano; }
    public void setFaixaPlano(FaixaPlano faixaPlano) { this.faixaPlano = faixaPlano; }

    public List<Cliente> getClientes() { return clientes; }
    public void setClientes(List<Cliente> clientes) { this.clientes = clientes; }
}
