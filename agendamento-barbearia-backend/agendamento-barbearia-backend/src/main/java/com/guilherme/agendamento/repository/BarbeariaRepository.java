package com.guilherme.agendamento.repository;

import com.guilherme.agendamento.entity.Barbearia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BarbeariaRepository extends JpaRepository<Barbearia, Long> {
}
