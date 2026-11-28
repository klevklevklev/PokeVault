package com.projetoJava.PokeVault.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.projetoJava.PokeVault.model.Cidade;
import com.projetoJava.PokeVault.service.LocalidadeService;

@RestController
public class LocalidadeController {

    private final LocalidadeService localidadeService;

    public LocalidadeController(LocalidadeService localidadeService) {
        this.localidadeService = localidadeService;
    }

    @GetMapping("/api/cidades")
    public List<Cidade> getCidadesPorEstado(@RequestParam String estado) {
        return localidadeService.findCidadesByEstado(estado);
    }
}
