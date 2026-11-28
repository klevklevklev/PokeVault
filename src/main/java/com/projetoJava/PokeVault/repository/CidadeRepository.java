package com.projetoJava.PokeVault.repository;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.projetoJava.PokeVault.model.Cidade;

public interface CidadeRepository extends ListCrudRepository<Cidade, Long> {

    List<Cidade> findByEstadoSiglaOrderByNomeAsc(String estadoSigla);
}
