package com.projetoJava.PokeVault.repository;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.projetoJava.PokeVault.model.Estado;

public interface EstadoRepository extends ListCrudRepository<Estado, Long> {

    List<Estado> findAllByOrderByNomeAsc();
}
