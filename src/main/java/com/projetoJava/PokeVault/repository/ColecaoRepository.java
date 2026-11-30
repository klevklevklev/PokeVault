package com.projetoJava.PokeVault.repository;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.projetoJava.PokeVault.model.Colecao;

public interface ColecaoRepository extends ListCrudRepository<Colecao, Long> {

    boolean existsByNomeAndUsuarioId(String nome, Long usuarioId);

    boolean existsByNomeAndUsuarioIdAndIdNot(String nome, Long usuarioId, Long id);

    List<Colecao> findByUsuarioIdOrderByNomeAsc(Long usuarioId);

    long countByUsuarioId(Long usuarioId);
}
