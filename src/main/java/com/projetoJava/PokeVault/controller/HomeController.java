package com.projetoJava.PokeVault.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.projetoJava.PokeVault.model.MinhaCarta;
import com.projetoJava.PokeVault.model.UsuarioSessao;
import com.projetoJava.PokeVault.service.CartaService;
import com.projetoJava.PokeVault.service.ColecaoService;
import com.projetoJava.PokeVault.service.MinhaCartaService;
import com.projetoJava.PokeVault.service.UsuarioService;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

    private final ColecaoService colecaoService;
    private final CartaService cartaService;
    private final MinhaCartaService minhaCartaService;
    private final UsuarioService usuarioService;

    public HomeController(ColecaoService colecaoService, CartaService cartaService,
                          MinhaCartaService minhaCartaService, UsuarioService usuarioService) {
        this.colecaoService = colecaoService;
        this.cartaService = cartaService;
        this.minhaCartaService = minhaCartaService;
        this.usuarioService = usuarioService;
    }

    @GetMapping("/")
    public String index(HttpSession session) {
        if (session.getAttribute("usuarioLogado") != null) {
            return "redirect:/dashboard";
        }
        return "redirect:/login";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model) {
        UsuarioSessao sessao = (UsuarioSessao) session.getAttribute("usuarioLogado");

        usuarioService.findById(sessao.id()).ifPresent(u -> model.addAttribute("usuario", u));
        model.addAttribute("totalColecoes", colecaoService.countByUsuario(sessao.id()));
        model.addAttribute("totalCartas", cartaService.countByUsuario(sessao.id()));
        model.addAttribute("totalMinhasCartas", minhaCartaService.countByUsuario(sessao.id()));
        model.addAttribute("totalQuantidade", minhaCartaService.sumQuantidadeByUsuario(sessao.id()));

        List<MinhaCarta> ultimas = minhaCartaService.findUltimasByUsuario(sessao.id());
        model.addAttribute("ultimasCartas", ultimas);

        List<Long> cartaIds = ultimas.stream().map(MinhaCarta::getCartaId).distinct().toList();
        model.addAttribute("cartaNomes", cartaService.findNomesByIdAsMap(cartaIds));

        return "home";
    }
}
