import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { API_BASE_URL } from '../api-config';
import { Barbearia } from '../models/barbearia.model';
import { Profissional } from '../models/profissional.model';
import { Servico } from '../models/servico.model';
import { HorarioDisponivel } from '../models/horario-disponivel.model';
import { Agendamento, CriarAgendamentoRequest } from '../models/agendamento.model';

@Injectable({ providedIn: 'root' })
export class ApiService {

  constructor(private http: HttpClient) {}

  buscarBarbearia(id: number): Observable<Barbearia> {
    return this.http.get<Barbearia>(`${API_BASE_URL}/barbearias/${id}`);
  }

  listarProfissionais(barbeariaId: number): Observable<Profissional[]> {
    return this.http.get<Profissional[]>(`${API_BASE_URL}/profissionais`, {
      params: { barbeariaId }
    });
  }

  listarServicos(barbeariaId: number): Observable<Servico[]> {
    return this.http.get<Servico[]>(`${API_BASE_URL}/servicos`, {
      params: { barbeariaId }
    });
  }

  listarHorariosDisponiveis(profissionalId: number, data: string): Observable<HorarioDisponivel[]> {
    return this.http.get<HorarioDisponivel[]>(`${API_BASE_URL}/horarios`, {
      params: { profissionalId, data }
    });
  }

  criarAgendamento(payload: CriarAgendamentoRequest): Observable<Agendamento> {
    return this.http.post<Agendamento>(`${API_BASE_URL}/agendamentos`, payload);
  }
}
