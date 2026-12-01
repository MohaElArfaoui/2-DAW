package com.daw.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.daw.model.Ciudad;
import com.daw.model.Hobby;
import com.daw.model.Persona;
import com.daw.service.TesterService;

@RestController
public class TesterController {
	
	@Autowired
	private TesterService servicio;

	@GetMapping("/ciudades")
	public ResponseEntity<List<Ciudad>> findAllCiudades() {
		return ResponseEntity.ok().body(servicio.findAllCiudades());
	}
	
	@GetMapping("/ciudadesOrdenadasPorNombre")
	public ResponseEntity<List<Ciudad>> findAllCiudadesOrderByName() {
		return ResponseEntity.ok().body(servicio.findAllCiudadesOrderByName());
	}
	
	@GetMapping("/ciudadesPorCodigo/{key}")
	public ResponseEntity<Ciudad> findCiudadByKey(@PathVariable("key") String key) {
		return ResponseEntity.ok().body(servicio.findCiudadByKey(key));
	}
	
	@GetMapping("/personas")
	public ResponseEntity<List<Persona>> findAllPersonas() {
		return ResponseEntity.ok().body(servicio.findAllPersonas());
	}
	
	@GetMapping("/personasPorCiudad/{ciudadKey}")
	public ResponseEntity<List<Persona>> findAllPersonasByCiudad(@PathVariable("ciudadKey") String ciudadKey) {
		return ResponseEntity.ok().body(servicio.findAllPersonasByCiudad(ciudadKey));
	}
	
	@GetMapping("/personasPorFechaNacimiento")
	public ResponseEntity<List<Persona>> findAllPersonasByFechaNacimiento() {
		return ResponseEntity.ok().body(servicio.findAllPersonasByFechaNacimiento());
	}
	
	@GetMapping("/personasConOperador")
	public ResponseEntity<List<Persona>> findAllPersonasConOperador() {
		return ResponseEntity.ok().body(servicio.findAllPersonasConOperador());
	}
	
	@GetMapping("/personasSinHobbies")
	public ResponseEntity<List<Persona>> findAllPersonasSinHobbies() {
		return ResponseEntity.ok().body(servicio.findAllPersonasSinHobbies());
	}
	
	@GetMapping("/personasHobbyFutbol")
	public ResponseEntity<List<Persona>> findAllPersonasHobbyFutbol() {
		return ResponseEntity.ok().body(servicio.findAllPersonasHobbyFutbol());
	}
	
	@GetMapping("/hobbies")
	public ResponseEntity<List<Hobby>> findAllHobbies() {
		return ResponseEntity.ok().body(servicio.findAllHobbies());
	}
	
	@GetMapping("/hobbyMasHabitual")
	public ResponseEntity<Hobby> findHobbyMasHabitual() {
		return ResponseEntity.ok().body(servicio.findHobbyMasHabitual());
	}
		
}
