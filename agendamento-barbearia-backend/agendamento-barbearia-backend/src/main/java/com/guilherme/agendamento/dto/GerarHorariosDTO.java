package com.guilherme.agendamento.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public record GerarHorariosDTO(
        Long profissionalId,
        LocalDate dataInicio,
        LocalDate dataFim,
        LocalTime horaInicio,
        LocalTime horaFim,
        Integer duracaoMinutos,
        LocalTime pausaInicio,
        LocalTime pausaFim
) {}
