package com.daw.entity;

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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="jardin")
public class Jardin {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name = "codigo", nullable = false, length = 20)
	private String codigo;

	@Column(name = "extension", nullable = false)
	private Integer extension;
	
	@OneToMany(mappedBy = "jardin", fetch = FetchType.LAZY)
	@JsonIgnore
	private List<OrdenDeTrabajo> ordenesDeTrabajo;
	
	@OneToMany(mappedBy = "jardin", fetch = FetchType.LAZY)
	@JsonIgnore
	private List<Contrato> contratos;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name="id_propietario", referencedColumnName = "id", nullable = false, foreignKey = @ForeignKey(name="FK_JARDIN_PROPIETARIO"))
	private Propietario propietario;
	
	@ManyToMany(mappedBy = "jardines", fetch = FetchType.LAZY)
	@JsonIgnore
	private List<TipoPlanta> tiposPlanta;
	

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

	public Integer getExtension() {
		return extension;
	}

	public void setExtension(Integer extension) {
		this.extension = extension;
	}
	

	
}
