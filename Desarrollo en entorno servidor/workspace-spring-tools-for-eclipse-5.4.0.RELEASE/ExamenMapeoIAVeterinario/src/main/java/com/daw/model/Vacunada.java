package com.daw.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "vacunada")
public class Vacunada {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@Column(name = "fecha", nullable = false)
	private LocalDate fecha;
	
	@Column(name= "lote", nullable = false) 
	private Integer lote;
	
	@ManyToOne(fetch = FetchType.LAZY,optional = false)
	@JoinColumn(name = "id_vacuna", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name= "FK_VACUNADA_VACUNA"))
	private Vacuna vacuna;
	
	@ManyToOne(fetch = FetchType.LAZY,optional = false)
	@JoinColumn(name = "id_mascota", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name= "FK_VACUNADA_MASCOTA"))
	private Mascota mascota;
}
