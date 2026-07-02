package com.guilherme.agendamento.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record HorarioDisponivelDTO(
        Long id,
        Long profissionalId,
        LocalDate data,
        LocalTime horaInicio,
        LocalTime horaFim,
        boolean disponivel
) {}
