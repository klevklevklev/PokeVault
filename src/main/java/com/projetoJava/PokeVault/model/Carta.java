package com.projetoJava.PokeVault.model;

import org.springframework.data.annotation.Id;

public class Carta {

    @Id
    private Long id;
    private String nome;
    private String tipo;
    private String raridade;
    private String imagemUrl;
    private Integer hp;
    private Long colecaoId;
    private Long usuarioId;

    public Carta() {
    }

    public Carta(String nome, String tipo, String raridade, String imagemUrl, Integer hp, Long colecaoId) {
        this.nome = nome;
        this.tipo = tipo;
        this.raridade = raridade;
        this.imagemUrl = imagemUrl;
        this.hp = hp;
        this.colecaoId = colecaoId;
    }

    public Carta(String nome, String tipo, String raridade, String imagemUrl, Integer hp, Long colecaoId, Long usuarioId) {
        this.nome = nome;
        this.tipo = tipo;
        this.raridade = raridade;
        this.imagemUrl = imagemUrl;
        this.hp = hp;
        this.colecaoId = colecaoId;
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

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getRaridade() {
        return raridade;
    }

    public void setRaridade(String raridade) {
        this.raridade = raridade;
    }

    public String getImagemUrl() {
        return imagemUrl;
    }

    public void setImagemUrl(String imagemUrl) {
        this.imagemUrl = imagemUrl;
    }

    public Integer getHp() {
        return hp;
    }

    public void setHp(Integer hp) {
        this.hp = hp;
    }

    public Long getColecaoId() {
        return colecaoId;
    }

    public void setColecaoId(Long colecaoId) {
        this.colecaoId = colecaoId;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}
