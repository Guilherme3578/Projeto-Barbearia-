package com.guilherme.agendamento.controller;

import com.guilherme.agendamento.dto.AgendamentoDTO;
import com.guilherme.agendamento.dto.CriarAgendamentoDTO;
import com.guilherme.agendamento.service.AgendamentoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agendamentos")
public class AgendamentoController {

    private final AgendamentoService service;

    public AgendamentoController(AgendamentoService service) {
        this.service = service;
    }

    @GetMapping
    public List<AgendamentoDTO> listarPorCliente(@RequestParam Long clienteId) {
        return service.listarPorCliente(clienteId);
    }

    @PostMapping
    public ResponseEntity<AgendamentoDTO> criar(@RequestBody CriarAgendamentoDTO dto) {
        return ResponseEntity.ok(service.criar(dto));
    }

    @PatchMapping("/{id}/cancelar")
    public AgendamentoDTO cancelar(@PathVariable Long id) {
        return service.cancelar(id);
    }
}
