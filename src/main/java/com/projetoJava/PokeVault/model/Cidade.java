package com.projetoJava.PokeVault.model;

import org.springframework.data.annotation.Id;

public class Cidade {

    @Id
    private Long id;
    private String nome;
    private String estadoSigla;

    public Cidade() {
    }

    public Cidade(String nome, String estadoSigla) {
        this.nome = nome;
        this.estadoSigla = estadoSigla;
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

    public String getEstadoSigla() {
        return estadoSigla;
    }

    public void setEstadoSigla(String estadoSigla) {
        this.estadoSigla = estadoSigla;
    }
}
