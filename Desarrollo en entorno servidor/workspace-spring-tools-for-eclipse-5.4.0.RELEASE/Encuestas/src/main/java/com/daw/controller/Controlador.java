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

import com.daw.dto.HtmlDTO;
import com.daw.dto.EncuestaDTO;
import com.daw.service.Servicio;


@CrossOrigin(origins="*") 
@RestController
public class Controlador {
	
	@Autowired
	private Servicio servicio;
	
	@GetMapping({"/buscarHtmlPorId"})
	public ResponseEntity<HtmlDTO> buscarHtmlPorId(@RequestParam Integer id) {
		return ResponseEntity.ok().body(servicio.getHtmlById(id));
    }
	
	@GetMapping({"/buscarTodasLasEncuestas"})
	public ResponseEntity<List<EncuestaDTO>> buscarTodasLasEncuestas(){
		return ResponseEntity.ok().body(servicio.getAllEncuestas());
	}
	
	@PostMapping("/crearEncuesta")
	public ResponseEntity<String> crearEncuesta(@RequestBody EncuestaDTO encuestaDTO) {
		servicio.addEncuesta(encuestaDTO);
		return ResponseEntity.ok().body("Ok");
    }
	
	@DeleteMapping("/eliminarEncuesta")
	public ResponseEntity<String> eliminarEncuesta(@RequestParam Integer id) {
		servicio.deleteEncuesta(id);
		return ResponseEntity.ok().body("Ok");
    }
	
	
}
