package com.guilherme.agendamento.service;

import com.guilherme.agendamento.dto.ClienteDTO;
import com.guilherme.agendamento.entity.Cliente;
import com.guilherme.agendamento.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    public List<ClienteDTO> listar() {
        return repository.findAll().stream().map(this::toDTO).toList();
    }

    // usado pelo fluxo de agendamento: acha o cliente pelo telefone ou cria um novo
    public ClienteDTO buscarOuCriarPorTelefone(String telefone, String nome) {
        return toDTO(buscarOuCriarEntidadePorTelefone(telefone, nome, false));
    }

    public Cliente buscarOuCriarEntidadePorTelefone(String telefone, String nome, boolean aceitaNotificacao) {
        Cliente cliente = repository.findByTelefone(telefone)
                .orElseGet(() -> {
                    Cliente novo = new Cliente();
                    novo.setTelefone(telefone);
                    return novo;
                });
        cliente.setNome(nome);
        cliente.setAceitaNotificacao(aceitaNotificacao);
        return repository.save(cliente);
    }

    public ClienteDTO atualizar(Long id, ClienteDTO dto) {
        Cliente c = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente não encontrado: " + id));
        c.setNome(dto.nome());
        c.setAceitaNotificacao(dto.aceitaNotificacao());
        return toDTO(repository.save(c));
    }

    private ClienteDTO toDTO(Cliente c) {
        return new ClienteDTO(c.getId(), c.getNome(), c.getTelefone(), c.isAceitaNotificacao(), c.getPontosFidelidade());
    }
}
