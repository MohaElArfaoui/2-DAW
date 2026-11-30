package com.daw.model;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "cliente")
@DiscriminatorValue(value = "Cliente")
public class Cliente extends Persona {

	@Column(name="direccion", nullable = false, length = 50)
	private String direccion;
	
	@Column(name="email", nullable = true, length = 50)
	private String email;
	
	@OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	private List<Mascota> mascotas;
}
