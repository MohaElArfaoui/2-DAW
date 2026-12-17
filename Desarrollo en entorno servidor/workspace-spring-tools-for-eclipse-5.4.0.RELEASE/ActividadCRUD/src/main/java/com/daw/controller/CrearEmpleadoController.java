package com.daw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.daw.model.Empleado;
import com.daw.service.TesterService;

import jakarta.validation.Valid;

@RestController
@Validated
public class CrearEmpleadoController {
	
	@Autowired
	private TesterService servicio;
	
	@PostMapping("/api/empleados")
	public ResponseEntity<Empleado> crearEmpleado(@RequestBody @Valid EmpleadoDTO empleadoDTO){
		return ResponseEntity.status(HttpStatus.CREATED).body(servicio.crearEmpleado(empleadoDTO));
		
	}

}
