export interface Servico {
  id?: number;
  nome: string;
  fotoUrl: string;
  preco: number;
  duracaoMinutos: number;
  ativo: boolean;
  barbeariaId: number;
}
