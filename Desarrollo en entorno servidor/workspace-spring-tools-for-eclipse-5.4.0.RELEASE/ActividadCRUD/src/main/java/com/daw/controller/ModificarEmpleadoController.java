package com.daw.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.daw.model.Empleado;
import com.daw.service.TesterService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

@RestController
@Validated
public class ModificarEmpleadoController {
	
	@Autowired
	private TesterService servicio;
	
	@PutMapping("/api/empleados/{id}")
	public ResponseEntity<Empleado> modificarEmpleado(@PathVariable(name = "id") @NotNull Long idEmpleado, @RequestBody @Valid EmpleadoDTO empleadoDTO){
		return ResponseEntity.status(HttpStatus.OK).body(servicio.modificarEmpleado(idEmpleado, empleadoDTO));
		
	}

}
