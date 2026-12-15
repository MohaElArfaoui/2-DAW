import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Dado } from './dado/dado';


@Component({
  imports: [RouterOutlet, Dado],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App{
  title = 'proyecto002';
}