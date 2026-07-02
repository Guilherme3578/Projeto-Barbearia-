package com.guilherme.agendamento.dto;

import java.util.List;

public record CriarAgendamentoDTO(
        String clienteNome,
        String clienteTelefone,
        boolean aceitaNotificacao,
        Long profissionalId,
        List<Long> servicoIds,
        Long horarioDisponivelId
) {}
