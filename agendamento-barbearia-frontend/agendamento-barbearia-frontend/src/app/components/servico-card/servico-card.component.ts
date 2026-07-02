import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Servico } from '../../models/servico.model';

@Component({
  selector: 'app-servico-card',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './servico-card.component.html',
  styleUrl: './servico-card.component.css'
})
export class ServicoCardComponent {
  @Input({ required: true }) servico!: Servico;
  @Input() selecionado = false;
  @Output() selecionar = new EventEmitter<Servico>();
}
