package com.projetoJava.PokeVault.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.projetoJava.PokeVault.model.Cidade;
import com.projetoJava.PokeVault.model.Estado;
import com.projetoJava.PokeVault.repository.CidadeRepository;
import com.projetoJava.PokeVault.repository.EstadoRepository;

@Service
public class LocalidadeService {

    private final EstadoRepository estadoRepository;
    private final CidadeRepository cidadeRepository;

    public LocalidadeService(EstadoRepository estadoRepository, CidadeRepository cidadeRepository) {
        this.estadoRepository = estadoRepository;
        this.cidadeRepository = cidadeRepository;
    }

    public List<Estado> findAllEstados() {
        return estadoRepository.findAllByOrderByNomeAsc();
    }

    public List<Cidade> findCidadesByEstado(String estadoSigla) {
        if (estadoSigla == null || estadoSigla.trim().isEmpty()) {
            return List.of();
        }
        return cidadeRepository.findByEstadoSiglaOrderByNomeAsc(estadoSigla.trim().toUpperCase());
    }
}
