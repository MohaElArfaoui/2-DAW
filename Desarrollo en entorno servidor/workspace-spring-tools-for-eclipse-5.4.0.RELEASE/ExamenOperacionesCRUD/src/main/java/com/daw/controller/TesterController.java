package com.daw.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.daw.datamodel.entities.Actor;
import com.daw.datamodel.entities.Copia;
import com.daw.datamodel.entities.Pelicula;
import com.daw.datamodel.entities.Socio;
import com.daw.service.TesterService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
public class TesterController {
	
	@Autowired
	private TesterService servicio;

	@Tag(name = "1. Buscar todos los actores")
	@GetMapping({"/actores"})
	public ResponseEntity<List<Actor>> actores() {
		return ResponseEntity.ok().body(servicio.findAllActor());
	}
	
	@Tag(name = "2. Buscar todos las películas cuyo nombre contenga el texto ciudad (ignorando las mayúsculas y minusculas")
	@GetMapping({"/peliculas"})
	public ResponseEntity<List<Pelicula>> peliculasTextoCiudad() {
		return ResponseEntity.ok().body(servicio.findPeliculaTextoCiudad());
	}
	

	@Tag(name = "3. Contar las películas en las que haya participado el actor cuyo nombre artístico es Carlos Areces")
	@GetMapping({"/peliculas/carlosAreces"})
	public ResponseEntity<Long> peliculasCarlosAreces() {
		return ResponseEntity.ok().body(servicio.findPeliculaCarlosAreces());
	}
	
	
	@Tag(name = "4. Buscar las películas que tengan alguna copia en formato VHS y que pertenezcan a la categoría Terror")
	@GetMapping({"/peliculas/categoria"})
	public ResponseEntity<List<Pelicula>> peliculasCategoriaTerrorVHS() { 
		return ResponseEntity.ok().body(servicio.findPeliculaTerrorFormatoVHS());
	}
	
	@Tag(name = "5.Buscar los actores cuya fecha de nacimiento sea anterior a la fecha recibida como parámetro,\r\n"
			+ "ordenados por nombre real, nombre artístico y fecha de nacimiento (todos ascendentes) ")
	@GetMapping({"/actores/fechaNac"})
	public ResponseEntity<List<Actor>> actoresFechaNacimientoAnteriorAFechaRecibida(@RequestParam(name = "fecha") @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate fecha) {
		return ResponseEntity.ok().body(servicio.findActorRequisitoFecha(fecha));
	}
	
	@Tag(name = "6.Buscar las películas que se hayan alquilado entre las fechas recibidas como parámetro y que sean\r\n"
			+ "de categoría Comedia, ordenados por fecha de alquiler descendente y nombre de la película\r\n"
			+ "ascendente")
	@GetMapping({"/peliculas/alquiladas"})
	public ResponseEntity<List<Pelicula>> findPeliculasAlquiladasEntreFechasYComedia(@RequestParam(name = "fechaInicioAlquiler") @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate fechaInicioAlquiler,
			@RequestParam(name = "fechaFinalAlquiler") @DateTimeFormat(pattern = "dd/MM/yyyy") LocalDate fechaFinalAlquiler) {
		return ResponseEntity.ok().body(servicio.findPeliculasAlquiladasEntreFechasYComedia(fechaInicioAlquiler, fechaFinalAlquiler));
	}
	
	@Tag(name = "7. Buscar el actor que haya participado en más películas")
	@GetMapping("/actores/masPeliculas")
	public ResponseEntity<Actor> actorConMasPeliculas() {
	    return ResponseEntity.ok().body(servicio.findActorConMasPeliculas());
	}

	@Tag(name = "8. Contar las copias de formato DVD que hayan sido alquiladas alguna vez")
	@GetMapping("/copias/dvdAlquiladas")
	public ResponseEntity<Long> copiasDVDAlquiladas() {
	    return ResponseEntity.ok().body(servicio.countCopiasDVDAlquiladas());
	}

	@Tag(name = "9. Buscar los socios que no hayan alquilado nunca una Comedia")
	@GetMapping("/socios/sinComedia")
	public ResponseEntity<List<Socio>> sociosSinComedia() {
	    return ResponseEntity.ok().body(servicio.findSociosSinComedia());
	}

	@Tag(name = "10. Comprobar si existen socios que hayan alquilado alguna película en Blu-ray con Julián López")
	@GetMapping("/socios/blurayJulianLopez")
	public ResponseEntity<Boolean> existeSocioBlurayJulianLopez() {
	    return ResponseEntity.ok().body(servicio.existeSocioBlurayJulianLopez());
	}

	@Tag(name = "CRUD 1. Creación de Actor")
	@GetMapping({"/crearActor"})
	public ResponseEntity<Actor> crearActor(String nombreReal, String nombreArtistico, LocalDate fechaNacimiento) {
		return ResponseEntity.ok().body(servicio.crearActor(nombreReal, nombreArtistico, fechaNacimiento));
	}

	@Tag(name = "CRUD 2. Creación de una Película de categoría Drama con dos actores ya existentes")
	@GetMapping({"/crearPelicula"})
	public ResponseEntity<Pelicula> crearPelicula(String codigo, String nombre, Integer duracion, String categoria, String nombreArtisticoActor1, String nombreArtísticoActor2) {
		return ResponseEntity.ok().body(servicio.crearPelicula(codigo, nombre, duracion, categoria, nombreArtisticoActor1, nombreArtísticoActor2));
	}

	@Tag(name = "CRUD 3. Modificación de la Película: añadir un actor e incrementar duración 20 minutos")
	@GetMapping({"/modificarPelicula"})
	public ResponseEntity<Pelicula> modificarPelicula(Long id, String nombreArtisticoNuevoActor) {
		return ResponseEntity.ok().body(servicio.modificarPelicula(id, nombreArtisticoNuevoActor));
	}

	@Tag(name = "CRUD 4. Creación de una Copia en formato DVD, estado Disponible y número 1")
	@GetMapping({"/crearCopia"})
	public ResponseEntity<Copia> crearCopia(String codigoPelicula) {
		return ResponseEntity.ok().body(servicio.crearCopia("Disponible", 1, codigoPelicula, "DVD"));
	}

	@Tag(name = "CRUD 5. Eliminación de Copia usando cascade")
	@GetMapping({"/eliminarCopia"})
	public ResponseEntity<String> eliminarCopia(Long id) {
		servicio.eliminarCopia(id);
		return ResponseEntity.ok().body("Correcto");
	}

	@Tag(name = "CRUD 6. Eliminación de una Película sin usar cascade")
	@GetMapping({"/eliminarPelicula"})
	public ResponseEntity<String> eliminarPelicula(Long id) {
		servicio.eliminarPelicula(id);
		return ResponseEntity.ok().body("Correcto");
	}
	
	
}
