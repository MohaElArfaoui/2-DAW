package com.daw.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.daw.model.Ciudad;
import com.daw.model.Hobby;
import com.daw.model.Persona;
import com.daw.service.TesterService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
public class TesterController {
	
	@Autowired
	private TesterService servicio;

	@Tag(name = "1. Buscar todas las ciudades")
	@GetMapping("/ciudades")
	public ResponseEntity<List<Ciudad>> findAllCiudades() {
	    return ResponseEntity.ok().body(servicio.findAllCiudades());
	}

	@Tag(name = "2. Buscar las ciudades ordenadas por nombre descendente")
	@GetMapping("/ciudadesOrdenadasPorNombre")
	public ResponseEntity<List<Ciudad>> findAllCiudadesOrderByName() {
	    return ResponseEntity.ok().body(servicio.findAllCiudadesOrderByName());
	}

	@Tag(name = "3. Buscar una ciudad en base a su código X")
	@GetMapping("/ciudadesPorCodigo/{key}")
	public ResponseEntity<Ciudad> findCiudadByKey(@PathVariable("key") String key) {
	    return ResponseEntity.ok().body(servicio.findCiudadByKey(key));
	}

	@Tag(name = "4. Buscar todas las personas")
	@GetMapping("/personas")
	public ResponseEntity<List<Persona>> findAllPersonas() {
	    return ResponseEntity.ok().body(servicio.findAllPersonas());
	}

	@Tag(name = "5. Buscar todas las personas que viven en una ciudad con código X")
	@GetMapping("/personasPorCiudad/{ciudadKey}")
	public ResponseEntity<List<Persona>> findAllPersonasByCiudad(@PathVariable("ciudadKey") String ciudadKey) {
	    return ResponseEntity.ok().body(servicio.findAllPersonasByCiudad(ciudadKey));
	}

	@Tag(name = "6. Buscar todas las personas cuya fecha de nacimiento esté comprendida entre dos fechas")
	@GetMapping("/personasPorFechaNacimiento")
	public ResponseEntity<List<Persona>> findAllPersonasByFechaNacimiento(
	        @RequestParam("desde") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
	        @RequestParam("hasta") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta) {
	    return ResponseEntity.ok().body(servicio.findAllPersonasByFechaNacimiento(desde, hasta));
	}

	@Tag(name = "7. Buscar todas las personas que tengan operador asociado")
	@GetMapping("/personasConOperador")
	public ResponseEntity<List<Persona>> findAllPersonasConOperador() {
	    return ResponseEntity.ok().body(servicio.findAllPersonasConOperador());
	}

	@Tag(name = "8. Buscar todas las personas que no tengan hobbies")
	@GetMapping("/personasSinHobbies")
	public ResponseEntity<List<Persona>> findAllPersonasSinHobbies() {
	    return ResponseEntity.ok().body(servicio.findAllPersonasSinHobbies());
	}

	@Tag(name = "9. Buscar todas las personas con el hobby FÚTBOL")
	@GetMapping("/personasHobbyFutbol")
	public ResponseEntity<List<Persona>> findAllPersonasHobbyFutbol() {
	    return ResponseEntity.ok().body(servicio.findAllPersonasHobbyFutbol());
	}

	@Tag(name = "10. Buscar todos los hobbies")
	@GetMapping("/hobbies")
	public ResponseEntity<List<Hobby>> findAllHobbies() {
	    return ResponseEntity.ok().body(servicio.findAllHobbies());
	}

	@Tag(name = "11. Buscar el hobby que le gusta a más personas")
	@GetMapping("/hobbyMasHabitual")
	public ResponseEntity<Hobby> findHobbyMasHabitual() {
	    return ResponseEntity.ok().body(servicio.findHobbyMasHabitual());
	}
}
