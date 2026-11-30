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
@Table(name="tipo_mantenimiento")
public class TipoMantenimiento {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "codigo", nullable = false, length = 20)
	private String codigo;

	@Column(name = "nombre", nullable = false, length = 20)
	private String nombre;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name="rel_tipo_mantenimiento_contrato", 
	joinColumns = @JoinColumn(name="id_tipo_mantenimiento", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name="FK_TIPO_MANTENIMIENTO_CONTRATO")),
	inverseJoinColumns = @JoinColumn(name="id_contrato", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name="FK_CONTRATO_TIPO_MANTENIMIENTO")))
	private List<Contrato> contratos;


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


	
}
