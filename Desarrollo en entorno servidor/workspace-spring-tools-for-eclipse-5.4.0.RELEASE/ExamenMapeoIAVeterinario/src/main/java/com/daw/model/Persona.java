package com.daw.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name="persona")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "tipo_persona")
public abstract class Persona {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@Column(name="nombre", nullable = false, length = 30)
	private String nombre;
	
	@Column(name="apellido", nullable = false, length = 30)
	private String apellido;
	
	@Column(name="dni", nullable = false, length = 9, unique = true)
	private String dni;
	
	@Column(name="telefono", nullable = true)
	private Integer telefono;
}
