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
import com.projetoJava.PokeVault.model.MinhaCarta;
import com.projetoJava.PokeVault.repository.CartaRepository;
import com.projetoJava.PokeVault.repository.MinhaCartaRepository;

@ExtendWith(MockitoExtension.class)
class MinhaCartaServiceTest {

    @Mock
    private MinhaCartaRepository minhaCartaRepository;

    @Mock
    private CartaRepository cartaRepository;

    @InjectMocks
    private MinhaCartaService minhaCartaService;

    private Carta cartaDoUsuario(Long id, Long usuarioId) {
        Carta c = new Carta("Pikachu", "Elétrico", "Comum", null, 60, 1L, usuarioId);
        c.setId(id);
        return c;
    }

    @Test
    void saveDeveLancarExcecaoParaQuantidadeInvalida() {
        MinhaCarta mc = new MinhaCarta(1L, 10L, 0, "Perfeito", LocalDate.now(), null);
        when(cartaRepository.findById(10L)).thenReturn(Optional.of(cartaDoUsuario(10L, 1L)));

        assertThrows(IllegalArgumentException.class, () -> minhaCartaService.save(mc, 1L));
    }

    @Test
    void saveDeveLancarExcecaoParaDataAnteriorA1996() {
        MinhaCarta mc = new MinhaCarta(1L, 10L, 1, "Perfeito", LocalDate.of(1995, 12, 31), null);
        when(cartaRepository.findById(10L)).thenReturn(Optional.of(cartaDoUsuario(10L, 1L)));

        assertThrows(IllegalArgumentException.class, () -> minhaCartaService.save(mc, 1L));
    }

    @Test
    void saveDeveLancarExcecaoParaDataFutura() {
        MinhaCarta mc = new MinhaCarta(1L, 10L, 1, "Perfeito", LocalDate.now().plusDays(1), null);
        when(cartaRepository.findById(10L)).thenReturn(Optional.of(cartaDoUsuario(10L, 1L)));

        assertThrows(IllegalArgumentException.class, () -> minhaCartaService.save(mc, 1L));
    }

    @Test
    void saveDeveLancarExcecaoAoTentarEditarRegistroDeOutroUsuario() {
        MinhaCarta existente = new MinhaCarta(99L, 10L, 1, "Perfeito", LocalDate.now(), null);
        existente.setId(5L);

        MinhaCarta tentativa = new MinhaCarta(1L, 10L, 2, "Bom", LocalDate.now(), "roubada");
        tentativa.setId(5L);

        when(minhaCartaRepository.findById(5L)).thenReturn(Optional.of(existente));

        assertThrows(IllegalArgumentException.class, () -> minhaCartaService.save(tentativa, 1L));
    }

    @Test
    void saveDevePermitirEditarQuandoRegistroPertenceAoUsuario() {
        MinhaCarta existente = new MinhaCarta(1L, 10L, 1, "Perfeito", LocalDate.now(), null);
        existente.setId(5L);

        MinhaCarta edicao = new MinhaCarta(1L, 10L, 2, "Bom", LocalDate.now(), "atualizada");
        edicao.setId(5L);

        when(minhaCartaRepository.findById(5L)).thenReturn(Optional.of(existente));
        when(cartaRepository.findById(10L)).thenReturn(Optional.of(cartaDoUsuario(10L, 1L)));
        when(minhaCartaRepository.save(edicao)).thenReturn(edicao);

        MinhaCarta salva = minhaCartaService.save(edicao, 1L);
        assertEquals(2, salva.getQuantidade());
        verify(minhaCartaRepository).save(edicao);
    }

    @Test
    void deleteDeveLancarExcecaoQuandoRegistroPertenceAOutroUsuario() {
        MinhaCarta existente = new MinhaCarta(99L, 10L, 1, "Perfeito", LocalDate.now(), null);
        existente.setId(5L);
        when(minhaCartaRepository.findById(5L)).thenReturn(Optional.of(existente));

        assertThrows(IllegalArgumentException.class, () -> minhaCartaService.delete(5L, 1L));
    }
}
