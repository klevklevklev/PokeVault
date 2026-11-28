package com.projetoJava.PokeVault.model;

/**
 * Enum dos tipos de carta Pokémon aceitos pelo sistema.
 * Mantém o nome de exibição e a classe CSS correspondente para o badge.
 */
public enum TipoCarta {

    GRAMA("Grama", "type-grama"),
    FOGO("Fogo", "type-fogo"),
    AGUA("Água", "type-agua"),
    ELETRICO("Elétrico", "type-eletrico"),
    PSIQUICO("Psíquico", "type-psiquico"),
    LUTADOR("Lutador", "type-lutador"),
    NOTURNO("Noturno", "type-noturno"),
    METALICO("Metálico", "type-metalico"),
    DRAGAO("Dragão", "type-dragao"),
    INCOLOR("Incolor", "type-incolor"),
    FADA("Fada", "type-fada"),
    APOIADOR("Apoiador", "type-apoiador"),
    ITEM("Item", "type-item");

    private final String nomeExibicao;
    private final String classeCss;

    TipoCarta(String nomeExibicao, String classeCss) {
        this.nomeExibicao = nomeExibicao;
        this.classeCss = classeCss;
    }

    public String getNomeExibicao() {
        return nomeExibicao;
    }

    public String getClasseCss() {
        return classeCss;
    }

    /**
     * Busca o enum pelo nome de exibição (ex: "Grama", "Água").
     * @return o TipoCarta correspondente, ou null se não encontrado
     */
    public static TipoCarta fromNomeExibicao(String nome) {
        if (nome == null) return null;
        for (TipoCarta t : values()) {
            if (t.nomeExibicao.equals(nome)) {
                return t;
            }
        }
        return null;
    }
}
