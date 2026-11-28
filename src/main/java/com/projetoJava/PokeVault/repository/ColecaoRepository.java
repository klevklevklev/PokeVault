package com.projetoJava.PokeVault.repository;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.projetoJava.PokeVault.model.Colecao;

public interface ColecaoRepository extends ListCrudRepository<Colecao, Long> {

    boolean existsByNome(String nome);

    boolean existsByNomeAndIdNot(String nome, Long id);

    List<Colecao> findAllByOrderByNomeAsc();
}
