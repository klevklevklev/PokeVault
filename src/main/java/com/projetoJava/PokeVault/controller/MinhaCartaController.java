package com.projetoJava.PokeVault.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.projetoJava.PokeVault.model.MinhaCarta;
import com.projetoJava.PokeVault.model.UsuarioSessao;
import com.projetoJava.PokeVault.service.CartaService;
import com.projetoJava.PokeVault.service.MinhaCartaService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/minhas-cartas")
public class MinhaCartaController {

    private final MinhaCartaService minhaCartaService;
    private final CartaService cartaService;

    public MinhaCartaController(MinhaCartaService minhaCartaService, CartaService cartaService) {
        this.cartaService = cartaService;
        this.minhaCartaService = minhaCartaService;
    }

    @GetMapping
    public String listar(HttpSession session, Model model) {
        UsuarioSessao sessao = (UsuarioSessao) session.getAttribute("usuarioLogado");

        List<MinhaCarta> minhasCartas = minhaCartaService.findByUsuario(sessao.id());
        model.addAttribute("minhasCartas", minhasCartas);

        List<Long> cartaIds = minhasCartas.stream().map(MinhaCarta::getCartaId).distinct().toList();
        model.addAttribute("cartaInfo", cartaService.findAllByIdAsMap(cartaIds));
        model.addAttribute("tipoCssMap", cartaService.getTipoCssMap());
        model.addAttribute("usuario", sessao);

        return "minhas-cartas/list";
    }

    @GetMapping("/novo")
    public String novaMinhaCarta(HttpSession session, Model model) {
        UsuarioSessao sessao = (UsuarioSessao) session.getAttribute("usuarioLogado");
        model.addAttribute("minhaCarta", new MinhaCarta());
        model.addAttribute("cartas", cartaService.findByUsuario(sessao.id()));
        model.addAttribute("estados", minhaCartaService.getEstadosValidos());
        return "minhas-cartas/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, HttpSession session, Model model, RedirectAttributes redirectAttributes) {
        UsuarioSessao sessao = (UsuarioSessao) session.getAttribute("usuarioLogado");

        Optional<MinhaCarta> minhaCartaOpt = minhaCartaService.findById(id);
        if (minhaCartaOpt.isEmpty() || !minhaCartaOpt.get().getUsuarioId().equals(sessao.id())) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Registro não encontrado na sua coleção.");
            return "redirect:/minhas-cartas";
        }

        model.addAttribute("minhaCarta", minhaCartaOpt.get());
        model.addAttribute("cartas", cartaService.findByUsuario(sessao.id()));
        model.addAttribute("estados", minhaCartaService.getEstadosValidos());
        return "minhas-cartas/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute MinhaCarta minhaCarta, HttpSession session, RedirectAttributes redirectAttributes) {
        UsuarioSessao sessao = (UsuarioSessao) session.getAttribute("usuarioLogado");
        minhaCarta.setUsuarioId(sessao.id());

        minhaCartaService.save(minhaCarta, sessao.id());
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Carta salva na sua coleção!");
        return "redirect:/minhas-cartas";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, HttpSession session, RedirectAttributes redirectAttributes) {
        UsuarioSessao sessao = (UsuarioSessao) session.getAttribute("usuarioLogado");
        minhaCartaService.delete(id, sessao.id());
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Carta removida da sua coleção.");
        return "redirect:/minhas-cartas";
    }
}
