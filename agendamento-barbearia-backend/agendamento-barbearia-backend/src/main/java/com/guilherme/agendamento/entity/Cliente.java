package com.guilherme.agendamento.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cliente", uniqueConstraints = @UniqueConstraint(columnNames = "telefone"))
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String nome;

    // formato E.164, ex: 5511999998888
    @Column(nullable = false, length = 20)
    private String telefone;

    @Column(name = "aceita_notificacao", nullable = false)
    private boolean aceitaNotificacao = false;

    @Column(name = "pontos_fidelidade", nullable = false)
    private Integer pontosFidelidade = 0;

    public Cliente() {
    }

    // ---- getters e setters ----

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public boolean isAceitaNotificacao() {
        return aceitaNotificacao;
    }

    public void setAceitaNotificacao(boolean aceitaNotificacao) {
        this.aceitaNotificacao = aceitaNotificacao;
    }

    public Integer getPontosFidelidade() {
        return pontosFidelidade;
    }

    public void setPontosFidelidade(Integer pontosFidelidade) {
        this.pontosFidelidade = pontosFidelidade;
    }
}
