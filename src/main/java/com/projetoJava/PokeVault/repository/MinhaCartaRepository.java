package com.projetoJava.PokeVault.repository;

import java.util.List;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

import com.projetoJava.PokeVault.model.MinhaCarta;

public interface MinhaCartaRepository extends ListCrudRepository<MinhaCarta, Long> {

    long countByCartaId(Long cartaId);

    long countByUsuarioId(Long usuarioId);

    // @Query necessária: SUM agregado, sem equivalente derivado
    @Query("SELECT COALESCE(SUM(quantidade), 0) FROM minha_carta WHERE usuario_id = :usuarioId")
    long sumQuantidadeByUsuarioId(Long usuarioId);

    // @Query necessária: LIMIT 5 não suportado por derivação no Spring Data JDBC 3.4.x
    @Query("SELECT * FROM minha_carta WHERE usuario_id = :usuarioId ORDER BY data_aquisicao DESC LIMIT 5")
    List<MinhaCarta> findTop5ByUsuarioIdOrderByDataAquisicaoDesc(Long usuarioId);

    List<MinhaCarta> findByUsuarioIdOrderByDataAquisicaoDesc(Long usuarioId);
}
