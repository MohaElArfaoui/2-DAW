package com.daw.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="tipo_tarea")
public class TipoTarea {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "codigo", nullable = false, length = 20)
	private String codigo;

	@Column(name = "nombre", nullable = false, length = 20)
	private String nombre;
	
	@Column(name = "precio", nullable = false)
	private Integer precio;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name="rel_tipo_tarea_cuadrilla", 
	joinColumns = @JoinColumn(name="id_tipo_tarea", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name="FK_TIPO_TAREA_CUADRILLA")),
	inverseJoinColumns = @JoinColumn(name="id_cuadrilla", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name="FK_CUADRILLA_TIPO_TAREA")))
	private List<Cuadrilla> cuadrillas;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name="rel_tipo_tarea_orden_de_trabajo", 
	joinColumns = @JoinColumn(name="id_tipo_tarea", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name="FK_TIPO_TAREA_ORDEN_DE_TRABAJO")),
	inverseJoinColumns = @JoinColumn(name="id_orden_de_trabajo", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name="FK_ORDEN_DE_TRABAJO_TIPO_TAREA")))
	private List<OrdenDeTrabajo> ordenesDeTrabajo;
	
	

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

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getPrecio() {
		return precio;
	}

	public void setPrecio(Integer precio) {
		this.precio = precio;
	}


	
}
