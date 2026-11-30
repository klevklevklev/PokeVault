package com.projetoJava.PokeVault.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;

public class Colecao {

    @Id
    private Long id;
    private String nome;
    private String descricao;
    private LocalDate dataLancamento;
    private Long usuarioId;

    public Colecao() {
    }

    public Colecao(String nome, String descricao, LocalDate dataLancamento) {
        this.nome = nome;
        this.descricao = descricao;
        this.dataLancamento = dataLancamento;
    }

    public Colecao(String nome, String descricao, LocalDate dataLancamento, Long usuarioId) {
        this.nome = nome;
        this.descricao = descricao;
        this.dataLancamento = dataLancamento;
        this.usuarioId = usuarioId;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(LocalDate dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}
