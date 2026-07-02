package com.guilherme.agendamento.repository;

import com.guilherme.agendamento.entity.HorarioDisponivel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface HorarioDisponivelRepository extends JpaRepository<HorarioDisponivel, Long> {
    List<HorarioDisponivel> findByProfissionalIdAndDataAndDisponivelTrue(Long profissionalId, LocalDate data);

    boolean existsByProfissionalIdAndDataAndHoraInicio(Long profissionalId, LocalDate data, LocalTime horaInicio);
}
