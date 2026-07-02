import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

import { ApiService } from './services/api.service';
import { ChatFlowService } from './services/chat-flow.service';
import { ChatBubbleComponent } from './components/chat-bubble/chat-bubble.component';
import { ServicoCardComponent } from './components/servico-card/servico-card.component';

import { Barbearia } from './models/barbearia.model';
import { Servico } from './models/servico.model';
import { Profissional } from './models/profissional.model';
import { HorarioDisponivel } from './models/horario-disponivel.model';
import { CriarAgendamentoRequest } from './models/agendamento.model';

interface DiaDisponivel {
  iso: string;
  label: string;
}

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, FormsModule, ChatBubbleComponent, ServicoCardComponent],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {

  barbearia: Barbearia | null = null;
  servicos: Servico[] = [];
  profissionais: Profissional[] = [];
  diasDisponiveis: DiaDisponivel[] = [];
  horarios: HorarioDisponivel[] = [];

  carregandoHorarios = false;
  enviandoAgendamento = false;
  erroAgendamento: string | null = null;

  mostrandoDigitacao = true;
  nomeDigitado = '';

  // id da barbearia e telefone do cliente viriam da URL (?id=1&telefone=5511999998888),
  // igual ao link que o InBarberApp manda no WhatsApp
  private barbeariaId = Number(new URLSearchParams(window.location.search).get('id')) || 1;
  private telefoneDaUrl = new URLSearchParams(window.location.search).get('telefone') || '';

  constructor(
    private api: ApiService,
    public chat: ChatFlowService
  ) {}

  ngOnInit(): void {
    this.api.buscarBarbearia(this.barbeariaId).subscribe({
      next: (b) => this.barbearia = b,
      error: () => this.barbearia = { nome: 'Barbearia', logoUrl: '', mensagemSaudacao: 'Olá! Vamos agendar seu horário?' }
    });

    this.api.listarServicos(this.barbeariaId).subscribe({
      next: (lista) => this.servicos = lista,
      error: () => this.servicos = []
    });

    this.api.listarProfissionais(this.barbeariaId).subscribe({
      next: (lista) => this.profissionais = lista,
      error: () => this.profissionais = []
    });

    this.diasDisponiveis = this.gerarProximosDias(14);

    // simula o "digitando..." antes da primeira mensagem, igual ao original
    setTimeout(() => {
      this.mostrandoDigitacao = false;
    }, 900);
  }

  enviarNome(): void {
    const nome = this.nomeDigitado.trim();
    if (!nome) return;
    this.chat.definirNome(nome);
    this.nomeDigitado = '';
  }

  servicoEstaSelecionado(servico: Servico): boolean {
    return this.chat.dados().servicosSelecionados.some(s => s.id === servico.id);
  }

  totalFormatado(): string {
    return this.chat.valorTotal().toFixed(2);
  }

  formatarHora(hora: string): string {
    return hora.slice(0, 5);
  }

  onSelecionarData(dia: DiaDisponivel): void {
    const profissional = this.chat.dados().profissionalSelecionado;
    if (!profissional?.id) return;

    this.chat.definirData(dia.iso);
    this.horarios = [];
    this.carregandoHorarios = true;

    this.api.listarHorariosDisponiveis(profissional.id, dia.iso).subscribe({
      next: (lista) => {
        this.horarios = lista;
        this.carregandoHorarios = false;
      },
      error: () => {
        this.horarios = [];
        this.carregandoHorarios = false;
      }
    });
  }

  onSelecionarHorario(horario: HorarioDisponivel): void {
    this.chat.definirHorario(horario);
  }

  confirmarAgendamento(): void {
    const dados = this.chat.dados();
    if (!dados.profissionalSelecionado?.id || !dados.horarioSelecionado?.id || dados.servicosSelecionados.length === 0) {
      return;
    }

    const payload: CriarAgendamentoRequest = {
      clienteNome: dados.nome,
      clienteTelefone: this.telefoneDaUrl,
      aceitaNotificacao: dados.aceitaNotificacao,
      profissionalId: dados.profissionalSelecionado.id,
      servicoIds: dados.servicosSelecionados.map(s => s.id!),
      horarioDisponivelId: dados.horarioSelecionado.id
    };

    this.erroAgendamento = null;
    this.enviandoAgendamento = true;

    this.api.criarAgendamento(payload).subscribe({
      next: () => {
        this.enviandoAgendamento = false;
        this.chat.avancarPara('FINALIZADO');
      },
      error: () => {
        this.enviandoAgendamento = false;
        this.erroAgendamento = 'Não foi possível confirmar o agendamento. Esse horário pode ter sido reservado agora — escolha outro.';
      }
    });
  }

  private gerarProximosDias(quantidade: number): DiaDisponivel[] {
    const dias: DiaDisponivel[] = [];
    const formatador = new Intl.DateTimeFormat('pt-BR', { weekday: 'short', day: '2-digit', month: '2-digit' });

    for (let i = 0; i < quantidade; i++) {
      const data = new Date();
      data.setDate(data.getDate() + i);

      const iso = `${data.getFullYear()}-${String(data.getMonth() + 1).padStart(2, '0')}-${String(data.getDate()).padStart(2, '0')}`;
      const label = formatador.format(data).replace('.', '');

      dias.push({ iso, label });
    }

    return dias;
  }
}
