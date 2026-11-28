package com.projetoJava.PokeVault.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.projetoJava.PokeVault.model.UsuarioSessao;
import com.projetoJava.PokeVault.service.UsuarioService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/configuracoes")
public class ConfiguracaoController {

    private final UsuarioService usuarioService;

    public ConfiguracaoController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String index(HttpSession session, Model model) {
        UsuarioSessao sessao = (UsuarioSessao) session.getAttribute("usuarioLogado");
        usuarioService.findById(sessao.id()).ifPresent(u -> model.addAttribute("usuario", u));
        return "configuracoes/index";
    }

    @PostMapping("/alterar-senha")
    public String alterarSenha(@RequestParam String senhaAtual,
                               @RequestParam String novaSenha,
                               @RequestParam String confirmarNovaSenha,
                               HttpSession session,
                               RedirectAttributes redirectAttributes) {
        UsuarioSessao sessao = (UsuarioSessao) session.getAttribute("usuarioLogado");

        if (!novaSenha.equals(confirmarNovaSenha)) {
            redirectAttributes.addFlashAttribute("mensagemErro", "A confirmação da nova senha não confere.");
            return "redirect:/configuracoes";
        }

        usuarioService.alterarSenha(sessao.id(), senhaAtual, novaSenha);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Senha alterada com sucesso!");
        return "redirect:/configuracoes";
    }
}
