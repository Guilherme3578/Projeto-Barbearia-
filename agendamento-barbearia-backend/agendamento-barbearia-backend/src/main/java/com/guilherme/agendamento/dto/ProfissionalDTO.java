package com.guilherme.agendamento.dto;


public record ProfissionalDTO(
        Long id,
        String nome,
        String fotoUrl,
        boolean ativo,
        Long barbeariaId
) {}
