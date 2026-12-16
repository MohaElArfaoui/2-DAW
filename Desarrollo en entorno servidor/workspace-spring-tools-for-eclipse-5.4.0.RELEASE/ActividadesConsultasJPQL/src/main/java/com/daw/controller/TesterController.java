package com.daw.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.daw.controller.dto.CiudadDTO;
import com.daw.controller.dto.CrearPersonaDTO;
import com.daw.controller.dto.ModificarPersonaDTO;
import com.daw.model.Ciudad;
import com.daw.model.Hobby;
import com.daw.model.Persona;
import com.daw.service.TesterService;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@RestController
@Validated
public class TesterController {
	
	@Autowired
	private TesterService servicio;

	@Tag(name = "1. Buscar todas las ciudades")
	@GetMapping("/ciudades")
	public ResponseEntity<List<Ciudad>> findAllCiudades() {
		return ResponseEntity.ok().body(servicio.findAllCiudades());
	}
	
	@Tag(name = "2. Buscar las ciudades ordenadas por nombe descendente")
	@GetMapping("/ciudadesOrdenadasPorNombre")
	public ResponseEntity<List<Ciudad>> findAllCiudadesOrderByName() {
		return ResponseEntity.ok().body(servicio.findAllCiudadesOrderByName());
	}
	
	@Tag(name = "3. Buscar una ciudad en base a su código")
	@GetMapping("/ciudadesPorCodigo/{key}")
	public ResponseEntity<Ciudad> findCiudadByKey(@PathVariable("key") String key) {
		return ResponseEntity.ok().body(servicio.findCiudadByKey(key));
	}
	
	@Tag(name = "4. Buscar todas las personas")
	@GetMapping("/personas")
	public ResponseEntity<List<Persona>> findAllPersonas() {
		return ResponseEntity.ok().body(servicio.findAllPersonas());
	}
	
	@Tag(name = "5. Buscar todas las personas que viven en una ciudad por código")
	@GetMapping("/personasPorCiudad/{ciudadKey}")
	public ResponseEntity<List<Persona>> findAllPersonasByCiudad(@PathVariable("ciudadKey") String ciudadKey) {
		return ResponseEntity.ok().body(servicio.findAllPersonasByCiudad(ciudadKey));
	}
	
	@Tag(name = "6. Buscar todas las personas cuya fecha de nacimiento esté comprendida entre dos fechas")
	@GetMapping("/personasPorFechaNacimiento")
	public ResponseEntity<List<Persona>> findAllPersonasByFechaNacimiento(@RequestParam("fechaDesde") Date fechaDesde, @RequestParam("fechaHasta") Date fechaHasta) {
		return ResponseEntity.ok().body(servicio.findAllPersonasByFechaNacimiento(fechaDesde, fechaHasta));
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
		return ResponseEntity.ok().body(servicio.findAllPersonasHobbyFutbol("FÚTBOL"));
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
	
	@Tag(name = "1. Buscar personas que vivan en Córdoba o Cádiz")	 
	@GetMapping("/personasEnCadizOCordoba")
	public ResponseEntity<List<Persona>> findPersonasEnCadizOCordoba() {
		return ResponseEntity.ok().body(servicio.findPersonasEnCadizOCordoba());
	}
	
	@Tag(name = "2. Buscar la persona con más edad")	 
	@GetMapping("/personasConMasEdad")
	public ResponseEntity<Persona> findPersonasConMasEdad() {
		return ResponseEntity.ok().body(servicio.findPersonasConMasEdad());
	}
	
	@Tag(name = "3. Buscar una persona que viva en Sevilla y que tenga dos direcciones")
	@GetMapping("/personasDeSevillaConDosDirecciones")
	public ResponseEntity<Persona> personasDeSevillaConDosDirecciones() {
		return ResponseEntity.ok().body(servicio.findPersonasDeSevillaConDosDirecciones());
	}
	
	@Tag(name = "4. Buscar todas las ciudades donde viva alguien")
	@GetMapping("/ciudadesHabitadas")
	public ResponseEntity<List<Ciudad>> findCiudadesHabitadas() {
		return ResponseEntity.ok().body(servicio.findCiudadesHabitadas());
	}
	
	@Tag(name = "5. Crear una ciudad nueva (código y descripción a elegir)")
	@PostMapping("/ciudades")
	public ResponseEntity<Ciudad> crearCiudad(@Valid @RequestBody CiudadDTO ciudadDTO){
		return ResponseEntity.ok().body(servicio.crearCiudad(ciudadDTO));
	}
	
	@Tag(name = "6. Modificar el nombre de una ciudad en base a su código")
	@PutMapping("/ciudades/{codigo}")
	public ResponseEntity<Ciudad> modificarCiudad(@PathVariable(name = "codigo") @NotBlank String codigo, @Valid @RequestBody CiudadDTO ciudadDTO){
		return ResponseEntity.ok().body(servicio.modificarCiudad(codigo, ciudadDTO));
	}
	
	@Tag(name = "7. Eliminar una ciudad")
	@DeleteMapping("/ciudades/{id}")
	public ResponseEntity<String> eliminarCiudad(@PathVariable(name = "id") @NotNull Long idCiudad){
		servicio.eliminarCiudad(idCiudad);
		return ResponseEntity.ok().body("Ciudad eliminada con éxito");
	}
	
	@Tag(name = "8. Crear una persona nueva")
	@PostMapping("/personas")
	public ResponseEntity<Persona> crearPersona(@Valid @RequestBody CrearPersonaDTO crearPersonaDTO){
		return ResponseEntity.ok().body(servicio.crearPersonaDTO(crearPersonaDTO));
	}
	@Tag(name = "9. Eliminar una persona por su id")
	@DeleteMapping("/personas/{id}")
	public ResponseEntity<String> eliminarPersona(@PathVariable(name = "id") @NotNull Long idPersona){
		servicio.eliminarPersona(idPersona);
		return ResponseEntity.ok().body("Persona eliminada con éxito");
	}
	@Tag(name = "10. Modificar una persona por su id")
	@PutMapping("/personas/{id}")
	public ResponseEntity<String> modificarPersona(@PathVariable(name = "id") @NotNull Long idPersona, @RequestBody @Valid ModificarPersonaDTO modificarPersonaDTO){
		servicio.modificarPersona(idPersona, modificarPersonaDTO);
		return ResponseEntity.ok().body("Persona modificada con éxito");
	}
		
}
