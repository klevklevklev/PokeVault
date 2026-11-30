package com.projetoJava.PokeVault.service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.projetoJava.PokeVault.model.Carta;
import com.projetoJava.PokeVault.model.Colecao;
import com.projetoJava.PokeVault.model.TipoCarta;
import com.projetoJava.PokeVault.repository.CartaRepository;
import com.projetoJava.PokeVault.repository.ColecaoRepository;
import com.projetoJava.PokeVault.repository.MinhaCartaRepository;

@Service
public class CartaService {

    private static final List<String> TIPOS_VALIDOS = Arrays.stream(TipoCarta.values())
            .map(TipoCarta::getNomeExibicao)
            .toList();

    private static final Map<String, String> TIPO_CSS_MAP = Arrays.stream(TipoCarta.values())
            .collect(Collectors.toMap(TipoCarta::getNomeExibicao, TipoCarta::getClasseCss));

    private static final List<String> RARIDADES_VALIDAS = List.of(
        "Comum", "Incomum", "Rara", "Ultra Rara"
    );

    private final CartaRepository cartaRepository;
    private final ColecaoRepository colecaoRepository;
    private final MinhaCartaRepository minhaCartaRepository;

    public CartaService(CartaRepository cartaRepository, ColecaoRepository colecaoRepository,
                        MinhaCartaRepository minhaCartaRepository) {
        this.cartaRepository = cartaRepository;
        this.colecaoRepository = colecaoRepository;
        this.minhaCartaRepository = minhaCartaRepository;
    }

    public List<Carta> findByUsuario(Long usuarioId) {
        return cartaRepository.findByUsuarioIdOrderByNomeAsc(usuarioId);
    }

    public List<Carta> findComFiltrosByUsuario(Long usuarioId, String tipo, String raridade, Long colecaoId) {
        String tipoParam = (tipo == null || tipo.isEmpty()) ? null : tipo;
        String raridadeParam = (raridade == null || raridade.isEmpty()) ? null : raridade;
        return cartaRepository.findComFiltros(usuarioId, tipoParam, raridadeParam, colecaoId);
    }

    public Optional<Carta> findById(Long id) {
        return cartaRepository.findById(id);
    }

    /**
     * Busca todas as cartas cujos IDs estão na lista e retorna um Map<id, Carta>.
     * Elimina o problema N+1 de chamar findById em loop.
     */
    public Map<Long, Carta> findAllByIdAsMap(Iterable<Long> ids) {
        if (ids == null || !ids.iterator().hasNext()) {
            return Map.of();
        }
        return StreamSupport.stream(cartaRepository.findAllById(ids).spliterator(), false)
                .collect(Collectors.toMap(Carta::getId, Function.identity()));
    }

    /**
     * Busca os nomes das cartas cujos IDs estão na lista e retorna um Map<id, nome>.
     */
    public Map<Long, String> findNomesByIdAsMap(Iterable<Long> ids) {
        if (ids == null || !ids.iterator().hasNext()) {
            return Map.of();
        }
        return StreamSupport.stream(cartaRepository.findAllById(ids).spliterator(), false)
                .collect(Collectors.toMap(Carta::getId, Carta::getNome));
    }

    public long countByUsuario(Long usuarioId) {
        return cartaRepository.countByUsuarioId(usuarioId);
    }

    public List<String> getTiposValidos() {
        return TIPOS_VALIDOS;
    }

    public Map<String, String> getTipoCssMap() {
        return TIPO_CSS_MAP;
    }

    public List<String> getRaridadesValidas() {
        return RARIDADES_VALIDAS;
    }

    @Transactional
    public Carta save(Carta carta, Long usuarioLogadoId) {
        if (usuarioLogadoId == null) {
            throw new IllegalArgumentException("Usuário inválido ou não autenticado.");
        }
        if (carta.getId() != null) {
            Optional<Carta> existente = cartaRepository.findById(carta.getId());
            if (existente.isEmpty() || !usuarioLogadoId.equals(existente.get().getUsuarioId())) {
                throw new IllegalArgumentException("Carta não encontrada.");
            }
        }
        if (carta.getNome() == null || carta.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da carta é obrigatório.");
        }
        if (carta.getTipo() == null || carta.getTipo().trim().isEmpty()) {
            throw new IllegalArgumentException("O tipo da carta é obrigatório.");
        }
        if (TipoCarta.fromNomeExibicao(carta.getTipo()) == null) {
            throw new IllegalArgumentException("Tipo inválido: " + carta.getTipo());
        }
        if (carta.getRaridade() == null || carta.getRaridade().trim().isEmpty()) {
            throw new IllegalArgumentException("A raridade da carta é obrigatória.");
        }
        if (!RARIDADES_VALIDAS.contains(carta.getRaridade())) {
            throw new IllegalArgumentException("Raridade inválida: " + carta.getRaridade());
        }
        if (carta.getColecaoId() == null) {
            throw new IllegalArgumentException("A carta deve pertencer a uma coleção.");
        }
        Optional<Colecao> colecaoOpt = colecaoRepository.findById(carta.getColecaoId());
        if (colecaoOpt.isEmpty() || !usuarioLogadoId.equals(colecaoOpt.get().getUsuarioId())) {
            throw new IllegalArgumentException("A coleção selecionada não existe.");
        }
        if (carta.getHp() != null && carta.getHp() < 0) {
            throw new IllegalArgumentException("O HP não pode ser negativo.");
        }

        carta.setNome(carta.getNome().trim());
        carta.setUsuarioId(usuarioLogadoId);
        return cartaRepository.save(carta);
    }

    @Transactional
    public void delete(Long id, Long usuarioLogadoId) {
        Optional<Carta> carta = cartaRepository.findById(id);
        if (carta.isEmpty() || !usuarioLogadoId.equals(carta.get().getUsuarioId())) {
            throw new IllegalArgumentException("Carta não encontrada.");
        }

        long registrosVinculados = minhaCartaRepository.countByCartaId(id);
        if (registrosVinculados > 0) {
            throw new IllegalStateException(
                "Não é possível excluir esta carta. Existem " + registrosVinculados
                + " registro(s) em 'Minhas Cartas' vinculado(s) a ela. Remova-os antes de excluir a carta."
            );
        }

        cartaRepository.deleteById(id);
    }
}
