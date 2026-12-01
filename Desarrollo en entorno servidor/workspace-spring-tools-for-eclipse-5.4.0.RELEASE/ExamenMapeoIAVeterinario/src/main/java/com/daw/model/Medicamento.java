package com.daw.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="medicamento")
public class Medicamento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@Column(name="nombre", nullable = false, length = 50)
	private String nombre;
	
	@Column(name="codigo", nullable = false, unique = true, length = 10)
	private String codigo;

	@OneToMany(mappedBy = "medicamento", fetch = FetchType.LAZY)
	private List<Receta> recetas;
}
