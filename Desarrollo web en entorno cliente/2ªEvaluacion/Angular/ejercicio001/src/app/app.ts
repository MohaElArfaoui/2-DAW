// Component: el "decorador" que convierte una clase normal en un componente de Angular
import { Component } from '@angular/core';
@Component({
  selector: 'app-root',          // etiqueta con la que se usa el componente (<app-root> en index.html)
  templateUrl: './app.html',     // su HTML (el "template")
  styleUrl: './app.css'          // su CSS
})
export class App {
  /*
  // ===== EJERCICIO 4: Interpolación =====
  // Propiedades: todo lo que se declara aquí se puede mostrar en el HTML con {{ }}
  nombre = 'Rodriguez Pablo';
  edad = 40;
  email = 'rpablo@gmail.com';
  sueldos = [1700, 1600, 1900];  
  activo = true;                  
  sitio = 'http://www.google.com';

  // Métodos: también se pueden llamar desde el HTML → {{ esActivo() }}
  // Dentro de la clase, las propiedades se usan con "this." delante
  esActivo() {
    if (this.activo)
      return 'Trabajador Activo';
    else
      return 'Trabajador Inactivo';
  }

  ultimos3Sueldos() {
    let suma = 0;
    for (let x = 0; x < this.sueldos.length; x++)
      suma += this.sueldos[x];
    return suma;
  }
*/
/*
  // ===== EJERCICIO 5: *@if y *@for =====
  // (aquí van las propiedades y métodos nuevos del tutorial)


  nombre = 'Rodriguez Pablo';

  edad = 40;

  articulos = [{
    codigo: 1,
    descripcion: 'naranjas',
    precio: 540
  }, {
    codigo: 2,
    descripcion: 'manzanas',
    precio: 900
  }, {
    codigo: 3,
    descripcion: 'peras',
    precio: 490
  }];

  generarNumero() {
    return Math.floor(Math.random() * 3) + 1;
  }
}
*/
/* ===== EJERCICIO 6: 

    contador = 1;

  incrementar() {
    this.contador++;
  }

  decrementar() {
    this.contador--;
  }

   ====== FIN EJERCICIO 6:*/


   /* ===== EJERCICIO 7: 

 nombre ='';

 fijarNombre1() {
 this.nombre='Juan';
 }
 fijarNombre2() {
 this.nombre='Ana';
 }

   ====== FIN EJERCICIO 7:*/
}

