package com.projetoJava.PokeVault.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.projetoJava.PokeVault.model.Colecao;
import com.projetoJava.PokeVault.repository.CartaRepository;
import com.projetoJava.PokeVault.repository.ColecaoRepository;

@ExtendWith(MockitoExtension.class)
class ColecaoServiceTest {

    @Mock
    private ColecaoRepository colecaoRepository;

    @Mock
    private CartaRepository cartaRepository;

    @InjectMocks
    private ColecaoService colecaoService;

    @Test
    void saveDeveLancarExcecaoParaNomeDuplicadoNaCriacao() {
        Colecao nova = new Colecao("Base Set", "Primeira edição", LocalDate.of(1999, 1, 9));
        when(colecaoRepository.existsByNome("Base Set")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> colecaoService.save(nova));
    }

    @Test
    void saveDeveLancarExcecaoParaNomeDuplicadoNaEdicao() {
        Colecao editada = new Colecao("Base Set", "Editada", LocalDate.of(1999, 1, 9));
        editada.setId(2L);
        when(colecaoRepository.existsByNomeAndIdNot("Base Set", 2L)).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () -> colecaoService.save(editada));
    }

    @Test
    void saveDeveLancarExcecaoParaDataFutura() {
        Colecao futura = new Colecao("Futura", "Desc", LocalDate.now().plusDays(1));

        assertThrows(IllegalArgumentException.class, () -> colecaoService.save(futura));
    }

    @Test
    void saveDeveAceitarDataLancamentoNula() {
        Colecao semData = new Colecao("Promo", "Sem data", null);
        when(colecaoRepository.existsByNome("Promo")).thenReturn(false);
        when(colecaoRepository.save(semData)).thenReturn(semData);

        Colecao salva = colecaoService.save(semData);
        assertEquals("Promo", salva.getNome());
    }

    @Test
    void deleteDeveLancarExcecaoQuandoExistiremCartasVinculadas() {
        Colecao col = new Colecao("Base Set", "Desc", LocalDate.of(1999, 1, 9));
        col.setId(1L);
        when(colecaoRepository.findById(1L)).thenReturn(Optional.of(col));
        when(cartaRepository.countByColecaoId(1L)).thenReturn(3L);

        assertThrows(IllegalStateException.class, () -> colecaoService.delete(1L));
    }

    @Test
    void deleteDeveExcluirQuandoNaoHouverCartasVinculadas() {
        Colecao col = new Colecao("Base Set", "Desc", LocalDate.of(1999, 1, 9));
        col.setId(1L);
        when(colecaoRepository.findById(1L)).thenReturn(Optional.of(col));
        when(cartaRepository.countByColecaoId(1L)).thenReturn(0L);

        colecaoService.delete(1L);
        verify(colecaoRepository).deleteById(1L);
    }
}
