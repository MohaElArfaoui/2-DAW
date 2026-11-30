package com.daw.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "gato")
@PrimaryKeyJoinColumn(name = "id")
@DiscriminatorValue(value = "Gato")
public class Gato extends Mascota {

	
	@Column(name = "interior", nullable = false)
	private Boolean interior;
	
}
