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

import com.projetoJava.PokeVault.model.Carta;
import com.projetoJava.PokeVault.model.Colecao;
import com.projetoJava.PokeVault.repository.CartaRepository;
import com.projetoJava.PokeVault.repository.ColecaoRepository;
import com.projetoJava.PokeVault.repository.MinhaCartaRepository;

@ExtendWith(MockitoExtension.class)
class CartaServiceTest {

    @Mock
    private CartaRepository cartaRepository;

    @Mock
    private ColecaoRepository colecaoRepository;

    @Mock
    private MinhaCartaRepository minhaCartaRepository;

    @InjectMocks
    private CartaService cartaService;

    @Test
    void saveDeveLancarExcecaoParaTipoInvalido() {
        Carta carta = new Carta("Bulbasaur", "Planta", "Comum", null, 60, 1L);

        assertThrows(IllegalArgumentException.class, () -> cartaService.save(carta, 1L));
    }

    @Test
    void saveDeveLancarExcecaoParaRaridadeInvalida() {
        Carta carta = new Carta("Bulbasaur", "Grama", "Lendária", null, 60, 1L);

        assertThrows(IllegalArgumentException.class, () -> cartaService.save(carta, 1L));
    }

    @Test
    void saveDeveLancarExcecaoAoTentarEditarCartaDeOutroUsuario() {
        Carta existente = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L, 99L);
        existente.setId(5L);

        Carta tentativa = new Carta("Pikachu", "Elétrico", "Rara", null, 70, 1L);
        tentativa.setId(5L);

        when(cartaRepository.findById(5L)).thenReturn(Optional.of(existente));

        assertThrows(IllegalArgumentException.class, () -> cartaService.save(tentativa, 1L));
    }

    @Test
    void saveDeveLancarExcecaoAoVincularColecaoDeOutroUsuario() {
        Carta carta = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L);
        Colecao colOutro = new Colecao("Base Set", "Desc", LocalDate.of(1999, 1, 9), 99L);
        colOutro.setId(1L);

        when(colecaoRepository.findById(1L)).thenReturn(Optional.of(colOutro));

        assertThrows(IllegalArgumentException.class, () -> cartaService.save(carta, 1L));
    }

    @Test
    void saveDeveSalvarQuandoDadosValidos() {
        Carta carta = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L);
        Colecao col = new Colecao("Base Set", "Desc", LocalDate.of(1999, 1, 9), 1L);
        col.setId(1L);

        when(colecaoRepository.findById(1L)).thenReturn(Optional.of(col));
        when(cartaRepository.save(carta)).thenReturn(carta);

        Carta salva = cartaService.save(carta, 1L);
        assertEquals("Pikachu", salva.getNome());
        assertEquals(1L, salva.getUsuarioId());
        verify(cartaRepository).save(carta);
    }

    @Test
    void deleteDeveLancarExcecaoQuandoExistirVinculoEmMinhaCarta() {
        Carta carta = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L, 1L);
        carta.setId(5L);
        when(cartaRepository.findById(5L)).thenReturn(Optional.of(carta));
        when(minhaCartaRepository.countByCartaId(5L)).thenReturn(2L);

        assertThrows(IllegalStateException.class, () -> cartaService.delete(5L, 1L));
    }

    @Test
    void deleteDeveLancarExcecaoQuandoCartaPertenceAOutroUsuario() {
        Carta carta = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L, 99L);
        carta.setId(5L);
        when(cartaRepository.findById(5L)).thenReturn(Optional.of(carta));

        assertThrows(IllegalArgumentException.class, () -> cartaService.delete(5L, 1L));
    }

    @Test
    void deleteDeveExcluirQuandoNaoHouverVinculos() {
        Carta carta = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L, 1L);
        carta.setId(5L);
        when(cartaRepository.findById(5L)).thenReturn(Optional.of(carta));
        when(minhaCartaRepository.countByCartaId(5L)).thenReturn(0L);

        cartaService.delete(5L, 1L);
        verify(cartaRepository).deleteById(5L);
    }
}
