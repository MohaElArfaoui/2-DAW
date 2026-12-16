import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Cronometro } from './cronometro/cronometro';

@Component({
  imports: [RouterOutlet, Cronometro],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  mensaje = '';

  actualizar(t: number) {
    this.mensaje = t + '(se actualiza cada 10 segundos)';
  }
}
