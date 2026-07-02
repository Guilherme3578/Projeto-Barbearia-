export interface Cliente {
  id?: number;
  nome: string;
  telefone: string;
  aceitaNotificacao: boolean;
  pontosFidelidade?: number;
}
