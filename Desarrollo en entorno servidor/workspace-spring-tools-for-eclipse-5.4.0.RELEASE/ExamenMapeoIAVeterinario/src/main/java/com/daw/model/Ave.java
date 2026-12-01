package com.daw.model;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "ave")
@PrimaryKeyJoinColumn(name = "id")
@DiscriminatorValue(value = "Ave")
public class Ave extends Mascota {

	
	@Column(name = "envergadura", nullable = false, scale = 2)
	private BigDecimal envergadura;
	
}
