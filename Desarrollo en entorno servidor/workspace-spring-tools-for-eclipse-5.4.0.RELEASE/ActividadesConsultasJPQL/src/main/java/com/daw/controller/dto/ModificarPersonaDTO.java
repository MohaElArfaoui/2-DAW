package com.daw.controller.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ModificarPersonaDTO {
	
	@NotBlank
	private String nombre;
	
	@NotNull
	@JsonFormat(pattern = "dd/MM/yyyy")
	private Date fechaNacimiento;
	
	@NotNull
	private Long idCiudad;
	
	
	@NotBlank
	private String direccion2;
	
	@NotBlank
	private String claveOperador;
	

	public ModificarPersonaDTO( String nombre,  Date fechaNacimiento,  Long idCiudad,
			 String direccion2,  String claveOperador) {
		this.nombre = nombre;
		this.fechaNacimiento = fechaNacimiento;
		this.idCiudad = idCiudad;
		this.direccion2 = direccion2;
		this.claveOperador = claveOperador;
	}

	public void setDireccion2(String direccion2) {
		this.direccion2 = direccion2;
	}

	public String getClaveOperador() {
		return claveOperador;
	}

	public void setClaveOperador(String claveOperador) {
		this.claveOperador = claveOperador;
	}
	

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	
	public Long getIdCiudad() {
		return idCiudad;
	}

	public void setIdCiudad(Long idCiudad) {
		this.idCiudad = idCiudad;
	}



	public String getDireccion2() {
		return direccion2;
	}

	
	
	
}
