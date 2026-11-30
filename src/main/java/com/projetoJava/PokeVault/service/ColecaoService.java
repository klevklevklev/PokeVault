package com.projetoJava.PokeVault.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.projetoJava.PokeVault.model.Colecao;
import com.projetoJava.PokeVault.repository.CartaRepository;
import com.projetoJava.PokeVault.repository.ColecaoRepository;

@Service
public class ColecaoService {

    private final ColecaoRepository colecaoRepository;
    private final CartaRepository cartaRepository;

    public ColecaoService(ColecaoRepository colecaoRepository, CartaRepository cartaRepository) {
        this.colecaoRepository = colecaoRepository;
        this.cartaRepository = cartaRepository;
    }

    public List<Colecao> findByUsuario(Long usuarioId) {
        return colecaoRepository.findByUsuarioIdOrderByNomeAsc(usuarioId);
    }

    public Map<Long, String> findNomesMapByUsuario(Long usuarioId) {
        return findByUsuario(usuarioId).stream()
                .collect(Collectors.toMap(Colecao::getId, Colecao::getNome));
    }

    public Optional<Colecao> findById(Long id) {
        return colecaoRepository.findById(id);
    }

    public long countByUsuario(Long usuarioId) {
        return colecaoRepository.countByUsuarioId(usuarioId);
    }

    @Transactional
    public Colecao save(Colecao colecao, Long usuarioLogadoId) {
        if (usuarioLogadoId == null) {
            throw new IllegalArgumentException("Usuário inválido ou não autenticado.");
        }
        if (colecao.getNome() == null || colecao.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da coleção é obrigatório.");
        }

        if (colecao.getDataLancamento() != null && colecao.getDataLancamento().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data de lançamento não pode ser posterior à data atual!");
        }

        String nomeLimpo = colecao.getNome().trim();

        if (colecao.getId() == null) {
            if (colecaoRepository.existsByNomeAndUsuarioId(nomeLimpo, usuarioLogadoId)) {
                throw new IllegalArgumentException("Já existe uma coleção com o nome '" + nomeLimpo + "'.");
            }
        } else {
            Optional<Colecao> existente = colecaoRepository.findById(colecao.getId());
            if (existente.isEmpty() || !usuarioLogadoId.equals(existente.get().getUsuarioId())) {
                throw new IllegalArgumentException("Coleção não encontrada.");
            }
            if (colecaoRepository.existsByNomeAndUsuarioIdAndIdNot(nomeLimpo, usuarioLogadoId, colecao.getId())) {
                throw new IllegalArgumentException("Já existe outra coleção com o nome '" + nomeLimpo + "'.");
            }
        }

        colecao.setNome(nomeLimpo);
        colecao.setUsuarioId(usuarioLogadoId);
        return colecaoRepository.save(colecao);
    }

    @Transactional
    public void delete(Long id, Long usuarioLogadoId) {
        Optional<Colecao> colecao = colecaoRepository.findById(id);
        if (colecao.isEmpty() || !usuarioLogadoId.equals(colecao.get().getUsuarioId())) {
            throw new IllegalArgumentException("Coleção não encontrada.");
        }

        long cartasVinculadas = cartaRepository.countByColecaoId(id);
        if (cartasVinculadas > 0) {
            throw new IllegalStateException(
                "Não é possível excluir esta coleção. Existem " + cartasVinculadas
                + " carta(s) vinculada(s) a ela. Remova as cartas antes de excluir a coleção."
            );
        }

        colecaoRepository.deleteById(id);
    }
}
