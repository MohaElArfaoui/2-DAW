package com.daw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.daw.service.TesterService;

import jakarta.validation.constraints.NotNull;

@RestController
@Validated
public class EliminarEmpleadoController {
	
	@Autowired
	private TesterService servicio;
	
	@DeleteMapping("/api/empleados/{id}")
	public ResponseEntity<String> eliminarEmpleado(@PathVariable(name = "id") @NotNull Long idEmpleado){
		servicio.eliminarEmpleado(idEmpleado);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).body("EMPLEADO ELIMINADO CON EXITO");		
	}

}
