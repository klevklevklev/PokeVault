package com.projetoJava.PokeVault.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.projetoJava.PokeVault.model.Carta;
import com.projetoJava.PokeVault.model.MinhaCarta;
import com.projetoJava.PokeVault.repository.CartaRepository;
import com.projetoJava.PokeVault.repository.MinhaCartaRepository;

@Service
public class MinhaCartaService {

    private static final List<String> ESTADOS_VALIDOS = List.of(
        "Perfeito", "Quase Perfeito", "Bom", "Usado"
    );

    private final MinhaCartaRepository minhaCartaRepository;
    private final CartaRepository cartaRepository;

    public MinhaCartaService(MinhaCartaRepository minhaCartaRepository, CartaRepository cartaRepository) {
        this.minhaCartaRepository = minhaCartaRepository;
        this.cartaRepository = cartaRepository;
    }

    public List<MinhaCarta> findByUsuario(Long usuarioId) {
        return minhaCartaRepository.findByUsuarioIdOrderByDataAquisicaoDesc(usuarioId);
    }

    public Optional<MinhaCarta> findById(Long id) {
        return minhaCartaRepository.findById(id);
    }

    public long countByUsuario(Long usuarioId) {
        return minhaCartaRepository.countByUsuarioId(usuarioId);
    }

    public long sumQuantidadeByUsuario(Long usuarioId) {
        return minhaCartaRepository.sumQuantidadeByUsuarioId(usuarioId);
    }

    public List<MinhaCarta> findUltimasByUsuario(Long usuarioId) {
        return minhaCartaRepository.findTop5ByUsuarioIdOrderByDataAquisicaoDesc(usuarioId);
    }

    public List<String> getEstadosValidos() {
        return ESTADOS_VALIDOS;
    }

    @Transactional
    public MinhaCarta save(MinhaCarta minhaCarta, Long usuarioLogadoId) {
        if (minhaCarta.getUsuarioId() == null) {
            throw new IllegalArgumentException("Usuário inválido ou não autenticado.");
        }

        // Segurança: se é edição, verificar que o registro pertence ao usuário logado
        if (minhaCarta.getId() != null) {
            Optional<MinhaCarta> existente = minhaCartaRepository.findById(minhaCarta.getId());
            if (existente.isEmpty() || !existente.get().getUsuarioId().equals(usuarioLogadoId)) {
                throw new IllegalArgumentException("Registro não encontrado na sua coleção.");
            }
        }

        if (minhaCarta.getCartaId() == null) {
            throw new IllegalArgumentException("É necessário selecionar uma carta.");
        }
        Optional<Carta> cartaOpt = cartaRepository.findById(minhaCarta.getCartaId());
        if (cartaOpt.isEmpty() || !usuarioLogadoId.equals(cartaOpt.get().getUsuarioId())) {
            throw new IllegalArgumentException("A carta selecionada não existe.");
        }
        if (minhaCarta.getQuantidade() == null || minhaCarta.getQuantidade() < 1) {
            throw new IllegalArgumentException("A quantidade deve ser no mínimo 1.");
        }
        if (minhaCarta.getEstado() == null || minhaCarta.getEstado().trim().isEmpty()) {
            throw new IllegalArgumentException("O estado de conservação da carta é obrigatório.");
        }
        if (!ESTADOS_VALIDOS.contains(minhaCarta.getEstado())) {
            throw new IllegalArgumentException("Estado de conservação inválido. Use: Perfeito, Quase Perfeito, Bom ou Usado.");
        }
        if (minhaCarta.getDataAquisicao() != null && minhaCarta.getDataAquisicao().isBefore(LocalDate.of(1996, 1, 1))) {
            throw new IllegalArgumentException("A data de aquisição não pode ser anterior ao ano de 1996!");
        }
        if (minhaCarta.getDataAquisicao() != null && minhaCarta.getDataAquisicao().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("A data de aquisição não pode ser posterior à data atual!");
        }

        return minhaCartaRepository.save(minhaCarta);
    }

    @Transactional
    public void delete(Long id, Long usuarioId) {
        Optional<MinhaCarta> opt = minhaCartaRepository.findById(id);
        if (opt.isEmpty() || !opt.get().getUsuarioId().equals(usuarioId)) {
            throw new IllegalArgumentException("Registro não encontrado na sua coleção.");
        }
        minhaCartaRepository.deleteById(id);
    }
}
