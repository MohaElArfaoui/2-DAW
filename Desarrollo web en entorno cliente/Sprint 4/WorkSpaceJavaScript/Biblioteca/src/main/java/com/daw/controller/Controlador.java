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

import com.daw.dto.LibroDTO;
import com.daw.dto.PrestamoDTO;
import com.daw.service.Servicio;

@CrossOrigin(origins = "*")
@RestController
public class Controlador {

	@Autowired
	private Servicio servicio;

	/************************* LIBROS *************************/

	@GetMapping("/buscarLibros")
	public ResponseEntity<List<LibroDTO>> buscarLibros() {
		return ResponseEntity.ok().body(servicio.getAllLibros());
	}

	// Devuelve una LISTA con un solo libro (o vacía si no existe)
	@GetMapping("/buscarLibroPorId")
	public ResponseEntity<List<LibroDTO>> buscarLibroPorId(@RequestParam Integer idLibro) {
		return ResponseEntity.ok().body(servicio.getLibroPorId(idLibro));
	}

	@PostMapping("/crearLibro")
	public ResponseEntity<String> crearLibro(@RequestBody LibroDTO libroDTO) {
		servicio.addLibro(libroDTO);
		return ResponseEntity.ok().body("Ok");
	}

	// Actualiza TODOS los campos del libro con ese idLibro
	@PutMapping("/actualizarLibro")
	public ResponseEntity<String> actualizarLibro(@RequestBody LibroDTO libroDTO) {
		servicio.updateLibro(libroDTO);
		return ResponseEntity.ok().body("Ok");
	}

	@DeleteMapping("/eliminarLibro")
	public ResponseEntity<String> eliminarLibro(@RequestParam Integer idLibro) {
		servicio.deleteLibro(idLibro);
		return ResponseEntity.ok().body("Ok");
	}

	/************************* PRÉSTAMOS *************************/

	@GetMapping("/buscarPrestamos")
	public ResponseEntity<List<PrestamoDTO>> buscarPrestamos() {
		return ResponseEntity.ok().body(servicio.getAllPrestamos());
	}

	@PostMapping("/crearPrestamo")
	public ResponseEntity<String> crearPrestamo(@RequestBody PrestamoDTO prestamoDTO) {
		servicio.addPrestamo(prestamoDTO);
		return ResponseEntity.ok().body("Ok");
	}

	@PutMapping("/devolverPrestamo")
	public ResponseEntity<String> devolverPrestamo(@RequestParam Integer idPrestamo) {
		servicio.devolverPrestamo(idPrestamo);
		return ResponseEntity.ok().body("Ok");
	}
}
