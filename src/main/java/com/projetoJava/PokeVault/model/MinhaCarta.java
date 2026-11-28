package com.projetoJava.PokeVault.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;

public class MinhaCarta {

    @Id
    private Long id;
    private Long usuarioId;
    private Long cartaId;
    private Integer quantidade;
    private String estado;
    private LocalDate dataAquisicao;
    private String observacoes;

    public MinhaCarta() {
    }

    public MinhaCarta(Long usuarioId, Long cartaId, Integer quantidade, String estado, LocalDate dataAquisicao, String observacoes) {
        this.usuarioId = usuarioId;
        this.cartaId = cartaId;
        this.quantidade = quantidade;
        this.estado = estado;
        this.dataAquisicao = dataAquisicao;
        this.observacoes = observacoes;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getCartaId() {
        return cartaId;
    }

    public void setCartaId(Long cartaId) {
        this.cartaId = cartaId;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDate getDataAquisicao() {
        return dataAquisicao;
    }

    public void setDataAquisicao(LocalDate dataAquisicao) {
        this.dataAquisicao = dataAquisicao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }
}
