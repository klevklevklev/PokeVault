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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.projetoJava.PokeVault.model.Carta;
import com.projetoJava.PokeVault.service.CartaService;
import com.projetoJava.PokeVault.service.ColecaoService;

@Controller
@RequestMapping("/cartas")
public class CartaController {

    private final CartaService cartaService;
    private final ColecaoService colecaoService;

    public CartaController(CartaService cartaService, ColecaoService colecaoService) {
        this.cartaService = cartaService;
        this.colecaoService = colecaoService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String tipo,
                         @RequestParam(required = false) String raridade,
                         @RequestParam(required = false) Long colecaoId,
                         Model model) {
        List<Carta> cartas = cartaService.findAllComFiltros(tipo, raridade, colecaoId);
        model.addAttribute("cartas", cartas);
        model.addAttribute("colecaoNomes", colecaoService.findAllNomesMap());
        model.addAttribute("colecoes", colecaoService.findAll());
        model.addAttribute("tipos", cartaService.getTiposValidos());
        model.addAttribute("tipoCssMap", cartaService.getTipoCssMap());
        model.addAttribute("raridades", cartaService.getRaridadesValidas());

        model.addAttribute("filtroTipo", tipo);
        model.addAttribute("filtroRaridade", raridade);
        model.addAttribute("filtroColecaoId", colecaoId);

        return "cartas/list";
    }

    @GetMapping("/novo")
    public String novaCarta(Model model) {
        model.addAttribute("carta", new Carta());
        model.addAttribute("colecoes", colecaoService.findAll());
        model.addAttribute("tipos", cartaService.getTiposValidos());
        model.addAttribute("raridades", cartaService.getRaridadesValidas());
        return "cartas/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Carta> carta = cartaService.findById(id);
        if (carta.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Carta não encontrada.");
            return "redirect:/cartas";
        }
        model.addAttribute("carta", carta.get());
        model.addAttribute("colecoes", colecaoService.findAll());
        model.addAttribute("tipos", cartaService.getTiposValidos());
        model.addAttribute("raridades", cartaService.getRaridadesValidas());
        return "cartas/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Carta carta, RedirectAttributes redirectAttributes) {
        cartaService.save(carta);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Carta salva com sucesso!");
        return "redirect:/cartas";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        cartaService.delete(id);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Carta excluída com sucesso!");
        return "redirect:/cartas";
    }
}
