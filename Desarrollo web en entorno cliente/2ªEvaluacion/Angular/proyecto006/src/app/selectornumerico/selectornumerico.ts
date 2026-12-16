import { Component, Input } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-selectornumerico',
  styleUrl: './selectornumerico.css',
  templateUrl: './selectornumerico.html',
})
export class Selectornumerico {
  
  @Input() minimo: number = 1;
  @Input() maximo: number = 1;
  actual: number = 1;

  ngOnInit() {
    this.actual = this.minimo;
  }

  incrementar() {
    if (this.actual < this.maximo)
      this.actual++;
  }

  decrementar() {
    if (this.actual > this.minimo)
      this.actual--;
  }

  fijar(v: number) {
    if (v >= this.minimo && v <= this.maximo)
      this.actual = v;
  }

}
