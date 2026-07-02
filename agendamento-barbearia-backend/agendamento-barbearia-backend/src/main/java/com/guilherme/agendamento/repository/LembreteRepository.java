package com.guilherme.agendamento.repository;

import com.guilherme.agendamento.entity.Lembrete;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface LembreteRepository extends JpaRepository<Lembrete, Long> {
    List<Lembrete> findByEnviadoFalseAndDispararEmBefore(LocalDateTime momento);
}
