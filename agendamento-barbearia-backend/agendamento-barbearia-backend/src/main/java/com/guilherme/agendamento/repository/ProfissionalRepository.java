package com.guilherme.agendamento.repository;

import com.guilherme.agendamento.entity.Profissional;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProfissionalRepository extends JpaRepository<Profissional, Long> {
    List<Profissional> findByBarbeariaIdAndAtivoTrue(Long barbeariaId);
}
