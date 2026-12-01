package com.daw.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name="autor")
@DiscriminatorValue(value = "Autor")
@PrimaryKeyJoinColumn(name = "id")
public class Autor extends Persona {

	
	@Column(name = "pais", nullable = false)
	private String pais;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(name="rel_libro_autor",
	joinColumns = @JoinColumn(name="id_autor", referencedColumnName = "id",foreignKey = @ForeignKey(name="FK_AUTOR_LIBRO")),
	inverseJoinColumns = @JoinColumn(name="id_libro", referencedColumnName = "id", foreignKey = @ForeignKey(name="FK_LIBRO_AUTOR")))
	private List<Libro> libros;

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public List<Libro> getLibros() {
		return libros;
	}

	public void setLibros(List<Libro> libros) {
		this.libros = libros;
	}
	
	
}
