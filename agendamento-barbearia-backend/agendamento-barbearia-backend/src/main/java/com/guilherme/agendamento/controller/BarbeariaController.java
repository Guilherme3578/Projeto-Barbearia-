package com.guilherme.agendamento.controller;

import com.guilherme.agendamento.dto.BarbeariaDTO;
import com.guilherme.agendamento.service.BarbeariaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barbearias")
public class BarbeariaController {

    private final BarbeariaService service;

    public BarbeariaController(BarbeariaService service) {
        this.service = service;
    }

    @GetMapping
    public List<BarbeariaDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public BarbeariaDTO buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    @PostMapping
    public ResponseEntity<BarbeariaDTO> criar(@RequestBody BarbeariaDTO dto) {
        return ResponseEntity.ok(service.criar(dto));
    }

    @PutMapping("/{id}")
    public BarbeariaDTO atualizar(@PathVariable Long id, @RequestBody BarbeariaDTO dto) {
        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
