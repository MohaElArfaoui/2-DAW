import { Component, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Selectornumerico } from './selectornumerico/selectornumerico';


@Component({
  imports: [RouterOutlet, Selectornumerico],
  selector: 'app-root',
  styleUrl: './app.css',
  templateUrl: './app.html',
})
export class App {
  protected readonly title = signal('proyecto005');
}
