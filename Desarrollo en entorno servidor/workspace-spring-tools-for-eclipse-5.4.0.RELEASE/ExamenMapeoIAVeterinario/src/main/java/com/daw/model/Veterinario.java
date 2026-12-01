package com.daw.model;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name = "veterinario")
@DiscriminatorValue(value = "Veterinario")
public class Veterinario extends Persona {

	@Column(name="num_colegiado", nullable = false, unique = true, length = 10)
	private String numColegiado;
	
	@Column(name="fecha_alta", nullable = true)
	private LocalDate fechaAlta;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name="rel_veterinario_especialidad", 
	joinColumns = @JoinColumn(name="id_veterinario", referencedColumnName = "id",foreignKey = @ForeignKey(name="FK_VETERINARIO_ESPECIALIDAD")),
	inverseJoinColumns = @JoinColumn(name="id_especialidad", referencedColumnName = "id",foreignKey = @ForeignKey(name="FK_ESPECIALIDAD_VETERINARIO")))
	private List<Especialidad> especialidades;
	
	@OneToMany(mappedBy = "veterinario", fetch = FetchType.LAZY)
	private List<Consulta> consultas;
}
