package com.daw.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.daw.dto.TareaDTO;
import com.daw.service.Servicio;

@CrossOrigin(origins = "*")
@RestController
public class Controlador {

	@Autowired
	private Servicio servicio;

	@GetMapping("/buscarTareas")
	public ResponseEntity<List<TareaDTO>> buscarTareas() {
		return ResponseEntity.ok().body(servicio.getAllTareas());
	}

	@PostMapping("/crearTarea")
	public ResponseEntity<String> crearTarea(@RequestBody TareaDTO tareaDTO) {
		servicio.addTarea(tareaDTO);
		return ResponseEntity.ok().body("Ok");
	}

	@PutMapping("/completarTarea")
	public ResponseEntity<String> completarTarea(@RequestParam Integer idTarea) {
		servicio.completarTarea(idTarea);
		return ResponseEntity.ok().body("Ok");
	}

	@DeleteMapping("/eliminarTarea")
	public ResponseEntity<String> eliminarTarea(@RequestParam Integer idTarea) {
		servicio.deleteTarea(idTarea);
		return ResponseEntity.ok().body("Ok");
	}
}
