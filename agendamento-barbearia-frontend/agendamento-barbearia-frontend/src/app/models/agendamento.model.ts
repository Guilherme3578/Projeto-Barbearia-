export interface CriarAgendamentoRequest {
  clienteNome: string;
  clienteTelefone: string;
  aceitaNotificacao: boolean;
  profissionalId: number;
  servicoIds: number[];
  horarioDisponivelId: number;
}

export interface Agendamento {
  id: number;
  clienteId: number;
  clienteNome: string;
  clienteTelefone: string;
  profissionalId: number;
  profissionalNome: string;
  servicoIds: number[];
  servicoNomes: string[];
  dataHora: string;
  status: string;
  valorTotal: number;
  duracaoTotalMinutos: number;
  criadoEm: string;
}
