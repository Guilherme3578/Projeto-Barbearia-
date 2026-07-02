package com.guilherme.agendamento.service;

import com.guilherme.agendamento.dto.ProfissionalDTO;
import com.guilherme.agendamento.entity.Barbearia;
import com.guilherme.agendamento.entity.Profissional;
import com.guilherme.agendamento.repository.BarbeariaRepository;
import com.guilherme.agendamento.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfissionalService {

    private final ProfissionalRepository repository;
    private final BarbeariaRepository barbeariaRepository;

    public ProfissionalService(ProfissionalRepository repository, BarbeariaRepository barbeariaRepository) {
        this.repository = repository;
        this.barbeariaRepository = barbeariaRepository;
    }

    public List<ProfissionalDTO> listarPorBarbearia(Long barbeariaId) {
        return repository.findByBarbeariaIdAndAtivoTrue(barbeariaId).stream().map(this::toDTO).toList();
    }

    public ProfissionalDTO criar(ProfissionalDTO dto) {
        Barbearia barbearia = barbeariaRepository.findById(dto.barbeariaId())
                .orElseThrow(() -> new RuntimeException("Barbearia não encontrada: " + dto.barbeariaId()));

        Profissional p = new Profissional();
        p.setNome(dto.nome());
        p.setFotoUrl(dto.fotoUrl());
        p.setAtivo(dto.ativo());
        p.setBarbearia(barbearia);
        return toDTO(repository.save(p));
    }

    public ProfissionalDTO atualizar(Long id, ProfissionalDTO dto) {
        Profissional p = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado: " + id));
        p.setNome(dto.nome());
        p.setFotoUrl(dto.fotoUrl());
        p.setAtivo(dto.ativo());
        return toDTO(repository.save(p));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private ProfissionalDTO toDTO(Profissional p) {
        return new ProfissionalDTO(p.getId(), p.getNome(), p.getFotoUrl(), p.isAtivo(), p.getBarbearia().getId());
    }
}
