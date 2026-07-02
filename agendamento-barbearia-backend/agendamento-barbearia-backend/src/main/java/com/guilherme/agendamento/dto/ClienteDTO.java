package com.guilherme.agendamento.dto;


public record ClienteDTO(
        Long id,
        String nome,
        String telefone,
        boolean aceitaNotificacao,
        Integer pontosFidelidade
) {}
