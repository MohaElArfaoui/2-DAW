package com.daw.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="mascota")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Mascota {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@Column(name="nombre", nullable = false, length = 50)
	private String nombre;
	
	@Column(name="fecha_nacimiento", nullable = false)
	private LocalDate fechaNacimiento;
	
	@Column(name="peso", nullable = false, scale = 2)
	private BigDecimal peso;

	@Lob
	@Basic(fetch = FetchType.LAZY)
	@Column(name="foto", nullable = false)
	private byte[] foto;
	
	@OneToMany(mappedBy = "mascota", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	private List<Consulta> consultas;
	
	@OneToMany(mappedBy = "mascota", fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)
	private List<Vacunada> vacunadas;
	
	@ManyToOne(fetch = FetchType.EAGER,optional = false)
	@JoinColumn(name = "id_mascota", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name= "FK_MASCOTA_CLIENTE"))
	private Cliente cliente;
}
