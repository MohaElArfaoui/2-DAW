package com.daw.controller.dto;

import jakarta.validation.constraints.NotBlank;

public class CiudadDTO {
	
	@NotBlank
	private String codigo;
	
	@NotBlank
	private String descripcion;

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
}
