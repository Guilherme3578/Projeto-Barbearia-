package com.guilherme.agendamento.repository;

import com.guilherme.agendamento.entity.Agendamento;
import com.guilherme.agendamento.entity.StatusAgendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    List<Agendamento> findByClienteIdOrderByDataHoraDesc(Long clienteId);
    List<Agendamento> findByProfissionalIdAndStatusAndDataHoraBetween(
            Long profissionalId, StatusAgendamento status, LocalDateTime inicio, LocalDateTime fim);
}
