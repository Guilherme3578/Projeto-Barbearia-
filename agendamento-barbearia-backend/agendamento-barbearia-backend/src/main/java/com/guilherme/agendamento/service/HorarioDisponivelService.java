package com.guilherme.agendamento.service;

import com.guilherme.agendamento.dto.GerarHorariosDTO;
import com.guilherme.agendamento.dto.HorarioDisponivelDTO;
import com.guilherme.agendamento.entity.HorarioDisponivel;
import com.guilherme.agendamento.entity.Profissional;
import com.guilherme.agendamento.repository.HorarioDisponivelRepository;
import com.guilherme.agendamento.repository.ProfissionalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class HorarioDisponivelService {

    private final HorarioDisponivelRepository repository;
    private final ProfissionalRepository profissionalRepository;

    public HorarioDisponivelService(HorarioDisponivelRepository repository, ProfissionalRepository profissionalRepository) {
        this.repository = repository;
        this.profissionalRepository = profissionalRepository;
    }

    public List<HorarioDisponivelDTO> listarDisponiveis(Long profissionalId, LocalDate data) {
        return repository.findByProfissionalIdAndDataAndDisponivelTrue(profissionalId, data)
                .stream().map(this::toDTO).toList();
    }

    public HorarioDisponivelDTO criar(HorarioDisponivelDTO dto) {
        Profissional profissional = profissionalRepository.findById(dto.profissionalId())
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado: " + dto.profissionalId()));

        HorarioDisponivel h = new HorarioDisponivel();
        h.setProfissional(profissional);
        h.setData(dto.data());
        h.setHoraInicio(dto.horaInicio());
        h.setHoraFim(dto.horaFim());
        h.setDisponivel(dto.disponivel());
        return toDTO(repository.save(h));
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public List<HorarioDisponivelDTO> gerarEmLote(GerarHorariosDTO dto) {
        Profissional profissional = profissionalRepository.findById(dto.profissionalId())
                .orElseThrow(() -> new RuntimeException("Profissional não encontrado: " + dto.profissionalId()));

        if (dto.dataInicio().isAfter(dto.dataFim())) {
            throw new IllegalArgumentException("dataInicio não pode ser depois de dataFim.");
        }
        if (!dto.horaInicio().isBefore(dto.horaFim())) {
            throw new IllegalArgumentException("horaInicio deve ser antes de horaFim.");
        }
        if (dto.duracaoMinutos() == null || dto.duracaoMinutos() <= 0) {
            throw new IllegalArgumentException("duracaoMinutos deve ser maior que zero.");
        }
        boolean temPausa = dto.pausaInicio() != null && dto.pausaFim() != null;
        if (temPausa && !dto.pausaInicio().isBefore(dto.pausaFim())) {
            throw new IllegalArgumentException("pausaInicio deve ser antes de pausaFim.");
        }

        List<HorarioDisponivel> novos = new ArrayList<>();
        for (LocalDate data = dto.dataInicio(); !data.isAfter(dto.dataFim()); data = data.plusDays(1)) {
            for (LocalTime inicio = dto.horaInicio();
                 !inicio.plusMinutes(dto.duracaoMinutos()).isAfter(dto.horaFim());
                 inicio = inicio.plusMinutes(dto.duracaoMinutos())) {

                LocalTime fim = inicio.plusMinutes(dto.duracaoMinutos());
                if (temPausa && inicio.isBefore(dto.pausaFim()) && fim.isAfter(dto.pausaInicio())) {
                    continue;
                }

                if (repository.existsByProfissionalIdAndDataAndHoraInicio(profissional.getId(), data, inicio)) {
                    continue;
                }

                HorarioDisponivel h = new HorarioDisponivel();
                h.setProfissional(profissional);
                h.setData(data);
                h.setHoraInicio(inicio);
                h.setHoraFim(fim);
                h.setDisponivel(true);
                novos.add(h);
            }
        }

        return repository.saveAll(novos).stream().map(this::toDTO).toList();
    }

    private HorarioDisponivelDTO toDTO(HorarioDisponivel h) {
        return new HorarioDisponivelDTO(h.getId(), h.getProfissional().getId(), h.getData(),
                h.getHoraInicio(), h.getHoraFim(), h.isDisponivel());
    }
}
