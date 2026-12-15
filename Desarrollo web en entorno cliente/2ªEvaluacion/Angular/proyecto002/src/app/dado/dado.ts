import { Component } from '@angular/core';

@Component({
  imports: [],
  selector: 'app-dado',
  styleUrl: './dado.css',
  templateUrl: './dado.html',
})
export class Dado {
  
  valor: number = Math.floor(Math.random() * 6) + 1;
}
