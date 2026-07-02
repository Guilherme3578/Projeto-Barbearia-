package com.guilherme.agendamento.service;

import com.guilherme.agendamento.dto.BarbeariaDTO;
import com.guilherme.agendamento.entity.Barbearia;
import com.guilherme.agendamento.repository.BarbeariaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BarbeariaService {

    private final BarbeariaRepository repository;

    public BarbeariaService(BarbeariaRepository repository) {
        this.repository = repository;
    }

    public List<BarbeariaDTO> listar() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    public BarbeariaDTO buscarPorId(Long id) {
        Barbearia b = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barbearia não encontrada: " + id));
        return toDTO(b);
    }

    public BarbeariaDTO criar(BarbeariaDTO dto) {
        Barbearia b = new Barbearia();
        b.setNome(dto.nome());
        b.setLogoUrl(dto.logoUrl());
        b.setMensagemSaudacao(dto.mensagemSaudacao());
        return toDTO(repository.save(b));
    }

    public BarbeariaDTO atualizar(Long id, BarbeariaDTO dto) {
        Barbearia b = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Barbearia não encontrada: " + id));
        b.setNome(dto.nome());
        b.setLogoUrl(dto.logoUrl());
        b.setMensagemSaudacao(dto.mensagemSaudacao());
        return toDTO(repository.save(b));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private BarbeariaDTO toDTO(Barbearia b) {
        return new BarbeariaDTO(b.getId(), b.getNome(), b.getLogoUrl(), b.getMensagemSaudacao());
    }
}
