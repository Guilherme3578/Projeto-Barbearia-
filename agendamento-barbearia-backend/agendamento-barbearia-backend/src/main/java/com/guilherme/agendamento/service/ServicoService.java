package com.guilherme.agendamento.service;

import com.guilherme.agendamento.dto.ServicoDTO;
import com.guilherme.agendamento.entity.Barbearia;
import com.guilherme.agendamento.entity.Servico;
import com.guilherme.agendamento.repository.BarbeariaRepository;
import com.guilherme.agendamento.repository.ServicoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServicoService {

    private final ServicoRepository repository;
    private final BarbeariaRepository barbeariaRepository;

    public ServicoService(ServicoRepository repository, BarbeariaRepository barbeariaRepository) {
        this.repository = repository;
        this.barbeariaRepository = barbeariaRepository;
    }

    public List<ServicoDTO> listarPorBarbearia(Long barbeariaId) {
        return repository.findByBarbeariaIdAndAtivoTrue(barbeariaId).stream().map(this::toDTO).toList();
    }

    public ServicoDTO criar(ServicoDTO dto) {
        Barbearia barbearia = barbeariaRepository.findById(dto.barbeariaId())
                .orElseThrow(() -> new RuntimeException("Barbearia não encontrada: " + dto.barbeariaId()));

        Servico s = new Servico();
        s.setNome(dto.nome());
        s.setFotoUrl(dto.fotoUrl());
        s.setPreco(dto.preco());
        s.setDuracaoMinutos(dto.duracaoMinutos());
        s.setAtivo(dto.ativo());
        s.setBarbearia(barbearia);
        return toDTO(repository.save(s));
    }

    public ServicoDTO atualizar(Long id, ServicoDTO dto) {
        Servico s = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Serviço não encontrado: " + id));
        s.setNome(dto.nome());
        s.setFotoUrl(dto.fotoUrl());
        s.setPreco(dto.preco());
        s.setDuracaoMinutos(dto.duracaoMinutos());
        s.setAtivo(dto.ativo());
        return toDTO(repository.save(s));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    private ServicoDTO toDTO(Servico s) {
        return new ServicoDTO(s.getId(), s.getNome(), s.getFotoUrl(), s.getPreco(),
                s.getDuracaoMinutos(), s.isAtivo(), s.getBarbearia().getId());
    }
}
