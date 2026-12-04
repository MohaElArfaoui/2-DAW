package com.daw.controllers.dtos;

import java.util.List;

import com.daw.datamodel.entity.Persona;

public class CiudadDTO {
	
	private Long id;
	
	private String codigo;
	
	private String nombre;
	
	private List<Persona> personas;


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public List<Persona> getPersonas() {
		return personas;
	}

	public void setPersonas(List<Persona> personas) {
		this.personas = personas;
	}


	
}
