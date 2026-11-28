package com.projetoJava.PokeVault.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.projetoJava.PokeVault.model.Carta;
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

        assertThrows(IllegalArgumentException.class, () -> cartaService.save(carta));
    }

    @Test
    void saveDeveLancarExcecaoParaRaridadeInvalida() {
        Carta carta = new Carta("Bulbasaur", "Grama", "Lendária", null, 60, 1L);

        assertThrows(IllegalArgumentException.class, () -> cartaService.save(carta));
    }

    @Test
    void saveDeveSalvarQuandoDadosValidos() {
        Carta carta = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L);
        when(colecaoRepository.existsById(1L)).thenReturn(true);
        when(cartaRepository.save(carta)).thenReturn(carta);

        Carta salva = cartaService.save(carta);
        assertEquals("Pikachu", salva.getNome());
        verify(cartaRepository).save(carta);
    }

    @Test
    void deleteDeveLancarExcecaoQuandoExistirVinculoEmMinhaCarta() {
        Carta carta = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L);
        carta.setId(5L);
        when(cartaRepository.findById(5L)).thenReturn(Optional.of(carta));
        when(minhaCartaRepository.countByCartaId(5L)).thenReturn(2L);

        assertThrows(IllegalStateException.class, () -> cartaService.delete(5L));
    }

    @Test
    void deleteDeveExcluirQuandoNaoHouverVinculos() {
        Carta carta = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L);
        carta.setId(5L);
        when(cartaRepository.findById(5L)).thenReturn(Optional.of(carta));
        when(minhaCartaRepository.countByCartaId(5L)).thenReturn(0L);

        cartaService.delete(5L);
        verify(cartaRepository).deleteById(5L);
    }
}
