package com.daw.controller;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmpleadoDTO {

	@NotBlank
	private String nombre;

	@NotBlank
    private String apellidos;

	@NotBlank
    private String email;

	@NotNull
	@JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaContratacion;

	@NotNull
    private Float salario;
    
	@NotBlank
    private String codigoCredencial;

	@NotNull
	@JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate fechaCaducidadCredencial;
	
	@NotNull
    private Boolean credencialActiva;
	
	@NotNull
    private Long departamentoId;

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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getFechaContratacion() {
		return fechaContratacion;
	}

	public void setFechaContratacion(LocalDate fechaContratacion) {
		this.fechaContratacion = fechaContratacion;
	}

	public Float getSalario() {
		return salario;
	}

	public void setSalario(Float salario) {
		this.salario = salario;
	}

	public String getCodigoCredencial() {
		return codigoCredencial;
	}

	public void setCodigoCredencial(String codigoCredencial) {
		this.codigoCredencial = codigoCredencial;
	}

	public LocalDate getFechaCaducidadCredencial() {
		return fechaCaducidadCredencial;
	}

	public void setFechaCaducidadCredencial(LocalDate fechaCaducidadCredencial) {
		this.fechaCaducidadCredencial = fechaCaducidadCredencial;
	}

	public Boolean getCredencialActiva() {
		return credencialActiva;
	}

	public void setCredencialActiva(Boolean credencialActiva) {
		this.credencialActiva = credencialActiva;
	}

	public Long getDepartamentoId() {
		return departamentoId;
	}

	public void setDepartamentoId(Long departamentoId) {
		this.departamentoId = departamentoId;
	}
	
	
    
}
