package com.daw.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.daw.controllers.dtos.CiudadDTO;
import com.daw.controllers.dtos.PersonaDTO;
import com.daw.services.ServicioPersonas;

@RestController
public class ControladorPersonas {
	
	@Autowired
	private ServicioPersonas servicio;
	
	@PostMapping("/personas")
	public ResponseEntity<PersonaDTO> crearPersona(@RequestBody PersonaDTO personaDTO){
		PersonaDTO persona = servicio.crearPersona(personaDTO);
		return ResponseEntity.ok().body(persona);
	}
	
	@PutMapping("/personas/{id}")
	public ResponseEntity<PersonaDTO> modificarPersona(@PathVariable(name="id") Long idPersona, @RequestBody PersonaDTO personaDTO){
		PersonaDTO persona = servicio.modificarPersona(idPersona, personaDTO);
		return ResponseEntity.ok().body(persona);
	}
	
	@GetMapping("/personas")
	public ResponseEntity<List<PersonaDTO>> buscarPersonas(){
		return ResponseEntity.ok().body(servicio.buscarPersonas());
	}
	
	@GetMapping("/ciudades")
	public ResponseEntity<List<CiudadDTO>> buscarCiudades(){
		return ResponseEntity.ok().body(servicio.buscarTodasLasCiudades());
	}
	

}
