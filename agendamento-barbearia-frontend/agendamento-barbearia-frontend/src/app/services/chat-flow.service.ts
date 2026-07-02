import { Injectable, signal } from '@angular/core';
import { Servico } from '../models/servico.model';
import { Profissional } from '../models/profissional.model';
import { HorarioDisponivel } from '../models/horario-disponivel.model';

export type EtapaChat =
  | 'SAUDACAO'
  | 'NOME'
  | 'NOTIFICACAO'
  | 'SERVICO'
  | 'PROFISSIONAL'
  | 'DATA'
  | 'HORARIO'
  | 'CONFIRMACAO'
  | 'FINALIZADO';

export interface DadosAgendamento {
  nome: string;
  telefone: string;
  aceitaNotificacao: boolean;
  servicosSelecionados: Servico[];
  profissionalSelecionado: Profissional | null;
  dataSelecionada: string | null;
  horarioSelecionado: HorarioDisponivel | null;
}

@Injectable({ providedIn: 'root' })
export class ChatFlowService {

  etapaAtual = signal<EtapaChat>('SAUDACAO');

  dados = signal<DadosAgendamento>({
    nome: '',
    telefone: '',
    aceitaNotificacao: false,
    servicosSelecionados: [],
    profissionalSelecionado: null,
    dataSelecionada: null,
    horarioSelecionado: null
  });

  avancarPara(etapa: EtapaChat): void {
    this.etapaAtual.set(etapa);
  }

  definirNome(nome: string): void {
    this.dados.update(d => ({ ...d, nome }));
    this.avancarPara('NOTIFICACAO');
  }

  definirNotificacao(aceita: boolean): void {
    this.dados.update(d => ({ ...d, aceitaNotificacao: aceita }));
    this.avancarPara('SERVICO');
  }

  alternarServico(servico: Servico): void {
    this.dados.update(d => {
      const jaSelecionado = d.servicosSelecionados.some(s => s.id === servico.id);
      const servicosSelecionados = jaSelecionado
        ? d.servicosSelecionados.filter(s => s.id !== servico.id)
        : [...d.servicosSelecionados, servico];
      return { ...d, servicosSelecionados };
    });
  }

  confirmarServicos(): void {
    if (this.dados().servicosSelecionados.length > 0) {
      this.avancarPara('PROFISSIONAL');
    }
  }

  definirProfissional(profissional: Profissional): void {
    this.dados.update(d => ({ ...d, profissionalSelecionado: profissional, dataSelecionada: null, horarioSelecionado: null }));
    this.avancarPara('DATA');
  }

  definirData(data: string): void {
    this.dados.update(d => ({ ...d, dataSelecionada: data, horarioSelecionado: null }));
    this.avancarPara('HORARIO');
  }

  definirHorario(horario: HorarioDisponivel): void {
    this.dados.update(d => ({ ...d, horarioSelecionado: horario }));
    this.avancarPara('CONFIRMACAO');
  }

  reiniciar(): void {
    this.dados.set({
      nome: '',
      telefone: '',
      aceitaNotificacao: false,
      servicosSelecionados: [],
      profissionalSelecionado: null,
      dataSelecionada: null,
      horarioSelecionado: null
    });
    this.avancarPara('SAUDACAO');
  }

  valorTotal(): number {
    return this.dados().servicosSelecionados.reduce((total, s) => total + s.preco, 0);
  }

  duracaoTotal(): number {
    return this.dados().servicosSelecionados.reduce((total, s) => total + s.duracaoMinutos, 0);
  }
}
