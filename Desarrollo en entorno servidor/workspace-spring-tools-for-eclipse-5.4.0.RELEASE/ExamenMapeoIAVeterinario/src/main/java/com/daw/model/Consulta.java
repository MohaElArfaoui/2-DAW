package com.daw.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="consutla")
public class Consulta {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@Column(name="nombre", nullable = false, length = 50)
	private String nombre;
	
	@Column(name="motivo", nullable = false, length = 50)
	private String motivo;
	
	@Column(name="diagnostico", nullable = false, length = 500)
	private String diagnostico;
	
	@Column(name="precio", nullable = false, scale = 2)
	private BigDecimal precio;
	
	@Column(name="fecha_hora", nullable = false)
	private LocalDateTime fechaHora;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "id_veterinario", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name= "FK_CONSULTA_VETERINARIO"))
	private Veterinario veterinario;
	
	@ManyToOne(fetch = FetchType.EAGER, optional = false)
	@JoinColumn(name = "id_mascota", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name= "FK_CONSULTA_MASCOTA"))
	private Mascota mascota;
	
	@OneToOne(fetch = FetchType.LAZY, optional = true)
	@JoinColumn(name = "id_factura", referencedColumnName = "id", nullable = true, foreignKey = @ForeignKey(name= "FK_CONSULTA_FACTURA"))
	private Factura factura;
	
	@OneToMany(mappedBy = "consulta", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	private List<Receta> recetas;
}
