package com.daw.entity;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="orden_de_trabajo")
public class OrdenDeTrabajo {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "codigo", nullable = false, length = 20)
	private String codigo;

	@Column(name = "fecha", nullable = false)
	private LocalDate fecha;
	
	@Column(name = "hora_inicio", nullable = false)
	private Integer horaInicio;
	
	@Column(name = "hora_fin", nullable = false)
	private Integer horaFin;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="id_jardinero", referencedColumnName = "id", foreignKey = @ForeignKey(name="FK_ORDEN_DE_TRABAJO_JARDINERO"))
	private Jardinero jardinero;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="id_cuadrilla", referencedColumnName = "id",  foreignKey = @ForeignKey(name="FK_ORDEN_DE_TRABAJO_CUADRILLA"))
	private Cuadrilla cuadrilla;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name="id_jardin", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name="FK_ORDEN_DE_TRABAJO_JARDIN"))
	private Jardin jardin;

	@ManyToMany(mappedBy = "ordenesDeTrabajo", fetch = FetchType.LAZY)
	@JsonIgnore
	private List<TipoTarea> tiposTarea;
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public Integer getHoraInicio() {
		return horaInicio;
	}

	public void setHoraInicio(Integer horaInicio) {
		this.horaInicio = horaInicio;
	}

	public Integer getHoraFin() {
		return horaFin;
	}

	public void setHoraFin(Integer horaFin) {
		this.horaFin = horaFin;
	}
	




	
}
