package com.guilherme.agendamento.service;

import com.guilherme.agendamento.dto.AgendamentoDTO;
import com.guilherme.agendamento.dto.CriarAgendamentoDTO;
import com.guilherme.agendamento.entity.*;
import com.guilherme.agendamento.repository.AgendamentoRepository;
import com.guilherme.agendamento.repository.HorarioDisponivelRepository;
import com.guilherme.agendamento.repository.ProfissionalRepository;
import com.guilherme.agendamento.repository.ServicoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class AgendamentoService {

    private final AgendamentoRepository repository;
    private final ClienteService clienteService;
    private final ProfissionalRepository profissionalRepository;
    private final ServicoRepository servicoRepository;
    private final HorarioDisponivelRepository horarioRepository;

    public AgendamentoService(AgendamentoRepository repository, ClienteService clienteService,
            ProfissionalRepository profissionalRepository, ServicoRepository servicoRepository,
            HorarioDisponivelRepository horarioRepository) {
        this.repository = repository;
        this.clienteService = clienteService;
        this.profissionalRepository = profissionalRepository;
        this.servicoRepository = servicoRepository;
        this.horarioRepository = horarioRepository;
    }

    public List<AgendamentoDTO> listarPorCliente(Long clienteId) {
        return repository.findByClienteIdOrderByDataHoraDesc(clienteId).stream().map(this::toDTO).toList();
    }

    @Transactional
    public AgendamentoDTO criar(CriarAgendamentoDTO dto) {
        Cliente cliente = clienteService.buscarOuCriarEntidadePorTelefone(
                dto.clienteTelefone(), dto.clienteNome(), dto.aceitaNotificacao());

        Profissional profissional = profissionalRepository.findById(dto.profissionalId())
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado: " + dto.profissionalId()));

        HorarioDisponivel horario = horarioRepository.findById(dto.horarioDisponivelId())
                .orElseThrow(() -> new RuntimeException("Horário não encontrado: " + dto.horarioDisponivelId()));

        if (!horario.isDisponivel()) {
            throw new IllegalStateException("Esse horário não está mais disponível.");
        }
        if (!horario.getProfissional().getId().equals(profissional.getId())) {
            throw new IllegalStateException("Esse horário não pertence ao profissional selecionado.");
        }

        List<Servico> servicos = servicoRepository.findAllById(dto.servicoIds());
        if (servicos.isEmpty()) {
            throw new IllegalStateException("Selecione ao menos um serviço.");
        }

        BigDecimal valorTotal = servicos.stream().map(Servico::getPreco).reduce(BigDecimal.ZERO, BigDecimal::add);
        int duracaoTotal = servicos.stream().mapToInt(Servico::getDuracaoMinutos).sum();

        Agendamento agendamento = new Agendamento();
        agendamento.setCliente(cliente);
        agendamento.setProfissional(profissional);
        agendamento.setServicos(new HashSet<>(servicos));
        agendamento.setHorario(horario);
        agendamento.setDataHora(LocalDateTime.of(horario.getData(), horario.getHoraInicio()));
        agendamento.setStatus(StatusAgendamento.AGENDADO);
        agendamento.setValorTotal(valorTotal);
        agendamento.setDuracaoTotalMinutos(duracaoTotal);

        horario.setDisponivel(false);
        horarioRepository.save(horario);

        return toDTO(repository.save(agendamento));
    }

    @Transactional
    public AgendamentoDTO cancelar(Long id) {
        Agendamento agendamento = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado: " + id));

        agendamento.setStatus(StatusAgendamento.CANCELADO);

        HorarioDisponivel horario = agendamento.getHorario();
        horario.setDisponivel(true);
        horarioRepository.save(horario);

        return toDTO(repository.save(agendamento));
    }

    private AgendamentoDTO toDTO(Agendamento a) {
        Set<Servico> servicos = a.getServicos();
        return new AgendamentoDTO(
                a.getId(),
                a.getCliente().getId(),
                a.getCliente().getNome(),
                a.getCliente().getTelefone(),
                a.getProfissional().getId(),
                a.getProfissional().getNome(),
                servicos.stream().map(Servico::getId).toList(),
                servicos.stream().map(Servico::getNome).toList(),
                a.getDataHora(),
                a.getStatus(),
                a.getValorTotal(),
                a.getDuracaoTotalMinutos(),
                a.getCriadoEm()
        );
    }
}
