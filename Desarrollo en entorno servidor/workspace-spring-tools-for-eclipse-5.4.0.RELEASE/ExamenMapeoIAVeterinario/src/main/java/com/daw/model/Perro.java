package com.daw.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "perro")
@PrimaryKeyJoinColumn(name = "id")
@DiscriminatorValue(value = "Perro")
public class Perro extends Mascota {

	@Column(name = "raza",nullable = false, length = 50)
	private String raza;
	
	@Column(name = "tiene_chip", nullable = false)
	private Boolean tieneChip;
	
}
