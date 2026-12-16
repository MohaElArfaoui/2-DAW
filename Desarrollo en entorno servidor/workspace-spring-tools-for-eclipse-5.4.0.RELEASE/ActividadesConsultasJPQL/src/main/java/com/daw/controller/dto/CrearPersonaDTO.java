package com.daw.controller.dto;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CrearPersonaDTO {
	
	@NotBlank
	private String nombre;

	@NotBlank
	private String apellido1;

	@NotBlank
	private String apellido2;
	
	@NotNull
	@JsonFormat(pattern = "dd/MM/yyyy")
	private Date fechaNacimiento;
	
	@NotNull
	private Float peso;
	
	@NotNull
	private Double altura;
	
	@NotNull
	private Long idCiudad;
	
	@NotBlank
	private String direccion1;
	
	@NotBlank
	private String direccion2;
	
	@NotNull
	private Long idHobby1;
	
	@NotNull
	private Long idHobby2;
	
	@NotBlank
	private String usuarioOperador;

	@NotBlank
	private String claveOperador;
	


	public String getUsuarioOperador() {
		return usuarioOperador;
	}

	public void setUsuarioOperador(String usuarioOperador) {
		this.usuarioOperador = usuarioOperador;
	}

	public String getClaveOperador() {
		return claveOperador;
	}

	public void setClaveOperador(String claveOperador) {
		this.claveOperador = claveOperador;
	}
	
	


	public CrearPersonaDTO() {
	}

	public CrearPersonaDTO(String nombre, String apellido1, String apellido2,
	        Date fechaNacimiento, Float peso, Double altura, Long idCiudad,
	        String direccion1, String direccion2, Long idHobby1, Long idHobby2,
	        String usuarioOperador, String claveOperador) {
	    this.nombre = nombre;
	    this.apellido1 = apellido1;
	    this.apellido2 = apellido2;
	    this.fechaNacimiento = fechaNacimiento;
	    this.peso = peso;
	    this.altura = altura;
	    this.idCiudad = idCiudad;
	    this.direccion1 = direccion1;
	    this.direccion2 = direccion2;
	    this.idHobby1 = idHobby1;
	    this.idHobby2 = idHobby2;
	    this.usuarioOperador = usuarioOperador;
	    this.claveOperador = claveOperador;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido1() {
		return apellido1;
	}

	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}

	public String getApellido2() {
		return apellido2;
	}

	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
	}

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public Float getPeso() {
		return peso;
	}

	public void setPeso(Float peso) {
		this.peso = peso;
	}

	public Double getAltura() {
		return altura;
	}

	public void setAltura(Double altura) {
		this.altura = altura;
	}

	public Long getIdCiudad() {
		return idCiudad;
	}

	public void setIdCiudad(Long idCiudad) {
		this.idCiudad = idCiudad;
	}

	public String getDireccion1() {
		return direccion1;
	}

	public void setDireccion1(String direccion1) {
		this.direccion1 = direccion1;
	}

	public String getDireccion2() {
		return direccion2;
	}

	public void setDireccion2(String direccion2) {
		this.direccion2 = direccion2;
	}

	public Long getIdHobby1() {
		return idHobby1;
	}

	public void setIdHobby1(Long idHobby1) {
		this.idHobby1 = idHobby1;
	}

	public Long getIdHobby2() {
		return idHobby2;
	}

	public void setIdHobby2(Long idHobby2) {
		this.idHobby2 = idHobby2;
	}
	
	
	
	
}
