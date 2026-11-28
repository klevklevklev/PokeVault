package com.projetoJava.PokeVault.controller;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.projetoJava.PokeVault.model.Colecao;
import com.projetoJava.PokeVault.service.ColecaoService;

@Controller
@RequestMapping("/colecoes")
public class ColecaoController {

    private final ColecaoService colecaoService;

    public ColecaoController(ColecaoService colecaoService) {
        this.colecaoService = colecaoService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("colecoes", colecaoService.findAll());
        return "colecoes/list";
    }

    @GetMapping("/novo")
    public String novaColecao(Model model) {
        model.addAttribute("colecao", new Colecao());
        return "colecoes/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        Optional<Colecao> colecao = colecaoService.findById(id);
        if (colecao.isEmpty()) {
            redirectAttributes.addFlashAttribute("mensagemErro", "Coleção não encontrada.");
            return "redirect:/colecoes";
        }
        model.addAttribute("colecao", colecao.get());
        return "colecoes/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Colecao colecao, RedirectAttributes redirectAttributes) {
        colecaoService.save(colecao);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Coleção salva com sucesso!");
        return "redirect:/colecoes";
    }

    @PostMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        colecaoService.delete(id);
        redirectAttributes.addFlashAttribute("mensagemSucesso", "Coleção excluída com sucesso!");
        return "redirect:/colecoes";
    }
}
