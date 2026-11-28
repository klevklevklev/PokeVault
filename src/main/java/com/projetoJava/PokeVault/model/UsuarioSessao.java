package com.projetoJava.PokeVault.model;

/**
 * Dados mínimos do usuário para armazenamento na sessão HTTP.
 * Não inclui senha nem outros dados sensíveis.
 */
public record UsuarioSessao(Long id, String nomeUsuario) {
}
