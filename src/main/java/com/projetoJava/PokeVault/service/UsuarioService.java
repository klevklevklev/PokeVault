package com.projetoJava.PokeVault.service;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.projetoJava.PokeVault.model.Usuario;
import com.projetoJava.PokeVault.model.UsuarioSessao;
import com.projetoJava.PokeVault.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private static final Pattern SENHA_PATTERN = Pattern.compile("^(?=.*[a-z])(?=.*[A-Z])(?=.*[^a-zA-Z0-9]).{6,}$");
    private static final Pattern CPF_PATTERN = Pattern.compile("^\\d{11}$");

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Transactional
    public Usuario cadastrar(String nomeUsuario, String senha, String cpf, String estado, String cidade) {
        if (nomeUsuario == null || nomeUsuario.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome de usuário é obrigatório.");
        }
        nomeUsuario = nomeUsuario.trim();

        if (usuarioRepository.existsByNomeUsuario(nomeUsuario)) {
            throw new IllegalArgumentException("Nome de usuário já está em uso.");
        }

        validarSenha(senha);

        String cpfLimpo = limparCpf(cpf);
        if (!CPF_PATTERN.matcher(cpfLimpo).matches()) {
            throw new IllegalArgumentException("CPF inválido. Deve conter exatamente 11 dígitos numéricos, sem letras.");
        }
        if (usuarioRepository.existsByCpf(cpfLimpo)) {
            throw new IllegalArgumentException("Este CPF já está cadastrado.");
        }

        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("O estado (UF) é obrigatório.");
        }
        if (cidade == null || cidade.trim().isEmpty()) {
            throw new IllegalArgumentException("A cidade é obrigatória.");
        }

        Usuario usuario = new Usuario(nomeUsuario, senha, cpfLimpo, estado.trim().toUpperCase(), cidade.trim());
        return usuarioRepository.save(usuario);
    }

    public Optional<UsuarioSessao> autenticar(String nomeUsuario, String senha) {
        if (nomeUsuario == null || senha == null) {
            return Optional.empty();
        }
        Optional<Usuario> usuarioOpt = usuarioRepository.findByNomeUsuario(nomeUsuario.trim());
        if (usuarioOpt.isPresent() && usuarioOpt.get().getSenha().equals(senha)) {
            Usuario u = usuarioOpt.get();
            return Optional.of(new UsuarioSessao(u.getId(), u.getNomeUsuario()));
        }
        return Optional.empty();
    }

    @Transactional
    public void alterarSenha(Long usuarioId, String senhaAtual, String novaSenha) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        if (!usuario.getSenha().equals(senhaAtual)) {
            throw new IllegalArgumentException("A senha inicial/atual informada está incorreta.");
        }

        validarSenha(novaSenha);
        usuario.setSenha(novaSenha);
        usuarioRepository.save(usuario);
    }

    @Transactional
    public void atualizarLocalizacao(Long usuarioId, String novoEstado, String novaCidade) {
        Usuario usuario = usuarioRepository.findById(usuarioId)
            .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));

        if (novoEstado == null || novoEstado.trim().isEmpty()) {
            throw new IllegalArgumentException("O estado é obrigatório.");
        }
        if (novaCidade == null || novaCidade.trim().isEmpty()) {
            throw new IllegalArgumentException("A cidade é obrigatória.");
        }

        usuario.setEstado(novoEstado.trim().toUpperCase());
        usuario.setCidade(novaCidade.trim());
        usuarioRepository.save(usuario);
    }

    public Optional<Usuario> findById(Long id) {
        return usuarioRepository.findById(id);
    }

    public Optional<Usuario> findByNomeUsuario(String nomeUsuario) {
        return usuarioRepository.findByNomeUsuario(nomeUsuario);
    }

    public List<Usuario> buscarComunidade(Long usuarioLogadoId, String estado, String cidade) {
        String estadoParam = (estado != null && !estado.trim().isEmpty()) ? estado.trim().toUpperCase() : null;
        String cidadeParam = (cidade != null && !cidade.trim().isEmpty()) ? cidade.trim() : null;
        return usuarioRepository.findComunidade(usuarioLogadoId, estadoParam, cidadeParam);
    }

    public List<String> getEstadosDisponiveis() {
        return usuarioRepository.findDistinctEstados();
    }

    public List<String> getCidadesDisponiveis() {
        return usuarioRepository.findDistinctCidades();
    }

    public static void validarSenha(String senha) {
        if (senha == null || !SENHA_PATTERN.matcher(senha).matches()) {
            throw new IllegalArgumentException(
                "A senha deve conter no mínimo 6 caracteres, incluindo pelo menos 1 letra maiúscula, 1 minúscula e 1 caractere especial (!@#$%^&* etc)."
            );
        }
    }

    public static String limparCpf(String cpf) {
        if (cpf == null) return "";
        return cpf.replaceAll("[^0-9]", "");
    }
}
