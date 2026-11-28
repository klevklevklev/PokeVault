package com.projetoJava.PokeVault.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.projetoJava.PokeVault.model.Usuario;
import com.projetoJava.PokeVault.model.UsuarioSessao;
import com.projetoJava.PokeVault.repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @Test
    void cadastrarDeveLancarExcecaoParaSenhaFraca() {
        when(usuarioRepository.existsByNomeUsuario("Ash")).thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> usuarioService.cadastrar("Ash", "123", "12345678901", "SP", "Sao Paulo"));
        assertThrows(IllegalArgumentException.class,
                () -> usuarioService.cadastrar("Ash", "abcdef", "12345678901", "SP", "Sao Paulo"));
        assertThrows(IllegalArgumentException.class,
                () -> usuarioService.cadastrar("Ash", "Abcdef", "12345678901", "SP", "Sao Paulo"));
    }

    @Test
    void cadastrarDeveLancarExcecaoParaCpfInvalido() {
        when(usuarioRepository.existsByNomeUsuario("Ash")).thenReturn(false);

        assertThrows(IllegalArgumentException.class,
                () -> usuarioService.cadastrar("Ash", "Senha@1", "12345", "SP", "Sao Paulo"));
        assertThrows(IllegalArgumentException.class,
                () -> usuarioService.cadastrar("Ash", "Senha@1", "123456789012", "SP", "Sao Paulo"));
    }

    @Test
    void cadastrarDeveLancarExcecaoParaNomeUsuarioDuplicado() {
        when(usuarioRepository.existsByNomeUsuario("Ash")).thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> usuarioService.cadastrar("Ash", "Senha@1", "12345678901", "SP", "Sao Paulo"));
    }

    @Test
    void cadastrarDeveLancarExcecaoParaCpfDuplicado() {
        when(usuarioRepository.existsByNomeUsuario("Ash")).thenReturn(false);
        when(usuarioRepository.existsByCpf("12345678901")).thenReturn(true);

        assertThrows(IllegalArgumentException.class,
                () -> usuarioService.cadastrar("Ash", "Senha@1", "123.456.789-01", "SP", "Sao Paulo"));
    }

    @Test
    void cadastrarDeveSalvarQuandoDadosValidos() {
        when(usuarioRepository.existsByNomeUsuario("Ash")).thenReturn(false);
        when(usuarioRepository.existsByCpf("12345678901")).thenReturn(false);
        when(usuarioRepository.save(any(Usuario.class))).thenAnswer(inv -> {
            Usuario u = inv.getArgument(0);
            u.setId(1L);
            return u;
        });

        Usuario salvo = usuarioService.cadastrar("Ash", "Senha@1", "123.456.789-01", "sp", "Sao Paulo");

        assertNotNull(salvo.getId());
        assertEquals("Ash", salvo.getNomeUsuario());
        assertEquals("12345678901", salvo.getCpf());
        assertEquals("SP", salvo.getEstado());
        verify(usuarioRepository).save(any(Usuario.class));
    }

    @Test
    void autenticarDeveRetornarSessaoSemSenhaQuandoCredenciaisValidas() {
        Usuario u = new Usuario("Ash", "Senha@1", "12345678901", "SP", "Sao Paulo");
        u.setId(10L);
        when(usuarioRepository.findByNomeUsuario("Ash")).thenReturn(Optional.of(u));

        Optional<UsuarioSessao> sessao = usuarioService.autenticar("Ash", "Senha@1");

        assertTrue(sessao.isPresent());
        assertEquals(10L, sessao.get().id());
        assertEquals("Ash", sessao.get().nomeUsuario());
    }

    @Test
    void autenticarDeveRetornarVazioQuandoSenhaIncorreta() {
        Usuario u = new Usuario("Ash", "Senha@1", "12345678901", "SP", "Sao Paulo");
        u.setId(10L);
        when(usuarioRepository.findByNomeUsuario("Ash")).thenReturn(Optional.of(u));

        Optional<UsuarioSessao> sessao = usuarioService.autenticar("Ash", "Errada@1");

        assertFalse(sessao.isPresent());
    }
}
