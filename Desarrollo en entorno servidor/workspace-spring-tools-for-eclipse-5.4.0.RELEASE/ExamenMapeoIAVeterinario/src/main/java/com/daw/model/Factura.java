package com.daw.model;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="factura")
public class Factura {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;
	
	@Column(name="numero", nullable = false, unique = true)
	private Integer numero;
	
	@Column(name="diagnostico", nullable = false, length = 50)
	private String diagnostico;
	
	@Column(name="importe", nullable = false, scale = 2)
	private BigDecimal importe;
	
	@Column(name="fecha", nullable = false)
	private LocalDate fecha;

	@OneToOne(fetch = FetchType.LAZY, mappedBy = "factura", cascade = CascadeType.REMOVE)
	private Consulta consulta;
}
