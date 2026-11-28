package com.projetoJava.PokeVault.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.ListCrudRepository;

import com.projetoJava.PokeVault.model.Usuario;

public interface UsuarioRepository extends ListCrudRepository<Usuario, Long> {

    Optional<Usuario> findByNomeUsuario(String nomeUsuario);

    boolean existsByNomeUsuario(String nomeUsuario);

    boolean existsByCpf(String cpf);

    // @Query necessária: filtros opcionais com CAST para PostgreSQL, sem equivalente derivado
    @Query("SELECT * FROM usuario WHERE id <> :usuarioLogadoId " +
           "AND (CAST(:estado AS VARCHAR) IS NULL OR estado = :estado) " +
           "AND (CAST(:cidade AS VARCHAR) IS NULL OR cidade = :cidade) " +
           "ORDER BY nome_usuario ASC")
    List<Usuario> findComunidade(Long usuarioLogadoId, String estado, String cidade);

    // @Query necessária: SELECT DISTINCT de coluna única, sem equivalente derivado
    @Query("SELECT DISTINCT estado FROM usuario ORDER BY estado ASC")
    List<String> findDistinctEstados();

    // @Query necessária: SELECT DISTINCT de coluna única, sem equivalente derivado
    @Query("SELECT DISTINCT cidade FROM usuario ORDER BY cidade ASC")
    List<String> findDistinctCidades();
}
