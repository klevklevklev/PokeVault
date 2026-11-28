package com.projetoJava.PokeVault.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.projetoJava.PokeVault.model.Usuario;
import com.projetoJava.PokeVault.model.UsuarioSessao;
import com.projetoJava.PokeVault.service.LocalidadeService;
import com.projetoJava.PokeVault.service.UsuarioService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    private final UsuarioService usuarioService;
    private final LocalidadeService localidadeService;

    public AuthController(UsuarioService usuarioService, LocalidadeService localidadeService) {
        this.usuarioService = usuarioService;
        this.localidadeService = localidadeService;
    }

    @GetMapping("/login")
    public String telaLogin(HttpSession session, Model model) {
        if (session.getAttribute("usuarioLogado") != null) {
            return "redirect:/dashboard";
        }
        return "login";
    }

    @PostMapping("/login")
    public String efetuarLogin(@RequestParam String nomeUsuario,
                               @RequestParam String senha,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        Optional<UsuarioSessao> sessaoOpt = usuarioService.autenticar(nomeUsuario, senha);
        if (sessaoOpt.isPresent()) {
            session.setAttribute("usuarioLogado", sessaoOpt.get());
            redirectAttributes.addFlashAttribute("mensagemSucesso",
                    "Bem-vindo de volta, Treinador " + sessaoOpt.get().nomeUsuario() + "!");
            return "redirect:/dashboard";
        } else {
            redirectAttributes.addFlashAttribute("mensagemErro", "Usuário ou senha incorretos.");
            return "redirect:/login";
        }
    }

    @GetMapping("/cadastrar")
    public String telaCadastro(HttpSession session, Model model) {
        if (session.getAttribute("usuarioLogado") != null) {
            return "redirect:/dashboard";
        }
        model.addAttribute("estados", localidadeService.findAllEstados());
        model.addAttribute("cidades", localidadeService.findAllCidades());
        return "cadastro";
    }

    @PostMapping("/cadastrar")
    public String efetuarCadastro(@RequestParam String nomeUsuario,
                                  @RequestParam String senha,
                                  @RequestParam String cpf,
                                  @RequestParam String estado,
                                  @RequestParam String cidade,
                                  HttpSession session,
                                  RedirectAttributes redirectAttributes) {
        try {
            Usuario novoUsuario = usuarioService.cadastrar(nomeUsuario, senha, cpf, estado, cidade);
            session.setAttribute("usuarioLogado",
                    new UsuarioSessao(novoUsuario.getId(), novoUsuario.getNomeUsuario()));
            redirectAttributes.addFlashAttribute("mensagemSucesso",
                    "Cadastro realizado com sucesso! Bem-vindo à Liga PokéVault.");
            return "redirect:/dashboard";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("mensagemErro", e.getMessage());
            redirectAttributes.addFlashAttribute("formNomeUsuario", nomeUsuario);
            redirectAttributes.addFlashAttribute("formCpf", cpf);
            redirectAttributes.addFlashAttribute("formEstado", estado);
            redirectAttributes.addFlashAttribute("formCidade", cidade);
            return "redirect:/cadastrar";
        }
    }

    @GetMapping("/logout")
    public String efetuarLogout(HttpSession session, RedirectAttributes redirectAttributes) {
        session.invalidate();
        redirectAttributes.addFlashAttribute("mensagemSucesso",
                "Você saiu da sua conta. Até a próxima jornada!");
        return "redirect:/login";
    }
}
