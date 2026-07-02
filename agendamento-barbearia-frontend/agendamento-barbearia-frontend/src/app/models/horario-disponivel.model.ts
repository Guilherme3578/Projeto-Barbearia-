export interface HorarioDisponivel {
  id: number;
  profissionalId: number;
  data: string;
  horaInicio: string;
  horaFim: string;
  disponivel: boolean;
}
