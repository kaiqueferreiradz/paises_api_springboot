package com.projeto.paisesSpring.pais;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity(name = "Paises")
@Table(name = "pais")
public class Pais {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String capital;
    @Enumerated(EnumType.STRING)
    private Continente continente;
    private Long populacao;
    private Boolean ativo;

    
    public Pais(DadosPais dados) {
        this.ativo = true;
        this.nome = dados.nome();
        this.capital = dados.capital();
        this.continente = dados.continente();
        this.populacao = dados.populacao();
    }
    public Pais() {
    
    }
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    	public String getCapital() {
        return capital;
    }
    public void setCapital(String capital) {
        this.capital = capital;
    }
    	public Continente getContinente() {
        return continente;
    }
    public void setContinente(Continente continente) {
        this.continente = continente;
    }
        public Long getPopulacao() {
        return populacao;
    }
    public void setPopulacao(Long populacao) {
        this.populacao = populacao;
    }
        public Boolean getAtivo() {
        return ativo;
    }
    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public void atualizar(DadosAtualizarPais dados) {
        if(dados.nome() != null)this.nome = dados.nome();
        if(dados.capital() != null)this.capital = dados.capital();
        if(dados.continente() != null)this.continente = dados.continente();
        if(dados.populacao() != null)this.populacao = dados.populacao();
    }
    public void inativar() {
        this.ativo = false;
    }
    public void reativar() {
        this.ativo = true;
    }

}
