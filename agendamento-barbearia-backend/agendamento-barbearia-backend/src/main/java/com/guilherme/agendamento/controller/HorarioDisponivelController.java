package com.guilherme.agendamento.controller;

import com.guilherme.agendamento.dto.GerarHorariosDTO;
import com.guilherme.agendamento.dto.HorarioDisponivelDTO;
import com.guilherme.agendamento.service.HorarioDisponivelService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/horarios")
public class HorarioDisponivelController {

    private final HorarioDisponivelService service;

    public HorarioDisponivelController(HorarioDisponivelService service) {
        this.service = service;
    }

    @GetMapping
    public List<HorarioDisponivelDTO> listarDisponiveis(
            @RequestParam Long profissionalId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        return service.listarDisponiveis(profissionalId, data);
    }

    @PostMapping
    public ResponseEntity<HorarioDisponivelDTO> criar(@RequestBody HorarioDisponivelDTO dto) {
        return ResponseEntity.ok(service.criar(dto));
    }

    @PostMapping("/gerar-lote")
    public ResponseEntity<List<HorarioDisponivelDTO>> gerarEmLote(@RequestBody GerarHorariosDTO dto) {
        return ResponseEntity.ok(service.gerarEmLote(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
