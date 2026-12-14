package com.daw.controllers.dtos;

import java.time.LocalDate;
import java.util.List;

public class PersonaDTO {
	
	private Long id;
	
	private String nombre;
	
	private String apellidos;
	
	private LocalDate fechaNacimiento;
	
	private Long idCiudad;
	
	private String direccion;
	
	private List<Long> hobbies;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public LocalDate getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(LocalDate fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public Long getIdCiudad() {
		return idCiudad;
	}

	public void setIdCiudad(Long idCiudad) {
		this.idCiudad = idCiudad;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public List<Long> getHobbies() {
		return hobbies;
	}

	public void setHobbies(List<Long> hobbies) {
		this.hobbies = hobbies;
	}
		
}
