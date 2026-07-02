package com.guilherme.agendamento.dto;

import com.guilherme.agendamento.entity.StatusAgendamento;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record AgendamentoDTO(
        Long id,
        Long clienteId,
        String clienteNome,
        String clienteTelefone,
        Long profissionalId,
        String profissionalNome,
        List<Long> servicoIds,
        List<String> servicoNomes,
        LocalDateTime dataHora,
        StatusAgendamento status,
        BigDecimal valorTotal,
        Integer duracaoTotalMinutos,
        LocalDateTime criadoEm
) {}
