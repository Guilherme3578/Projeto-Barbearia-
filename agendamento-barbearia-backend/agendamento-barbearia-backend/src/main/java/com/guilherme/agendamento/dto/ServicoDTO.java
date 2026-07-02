package com.guilherme.agendamento.dto;

import java.math.BigDecimal;

public record ServicoDTO(
        Long id,
        String nome,
        String fotoUrl,
        BigDecimal preco,
        Integer duracaoMinutos,
        boolean ativo,
        Long barbeariaId
) {}
