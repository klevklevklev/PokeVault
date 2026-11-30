package com.projetoJava.PokeVault.repository;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

import com.projetoJava.PokeVault.model.Carta;

public interface CartaRepository extends ListCrudRepository<Carta, Long> {

    List<Carta> findByColecaoId(Long colecaoId);

    long countByColecaoId(Long colecaoId);

    List<Carta> findByUsuarioIdOrderByNomeAsc(Long usuarioId);

    long countByUsuarioId(Long usuarioId);

    // @Query necessária: SELECT DISTINCT de coluna única, sem equivalente derivado
    @Query("SELECT DISTINCT tipo FROM carta ORDER BY tipo ASC")
    List<String> findDistinctTipos();

    // @Query necessária: SELECT DISTINCT de coluna única, sem equivalente derivado
    @Query("SELECT DISTINCT raridade FROM carta ORDER BY raridade ASC")
    List<String> findDistinctRaridades();

    // @Query necessária: filtros opcionais com CAST para PostgreSQL, sem equivalente derivado
    @Query("SELECT * FROM carta WHERE usuario_id = :usuarioId AND " +
           "(CAST(:tipo AS VARCHAR) IS NULL OR tipo = :tipo) AND " +
           "(CAST(:raridade AS VARCHAR) IS NULL OR raridade = :raridade) AND " +
           "(CAST(:colecaoId AS BIGINT) IS NULL OR colecao_id = :colecaoId) " +
           "ORDER BY nome ASC")
    List<Carta> findComFiltros(Long usuarioId, String tipo, String raridade, Long colecaoId);
}
