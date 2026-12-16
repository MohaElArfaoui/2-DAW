package com.daw.datamodel.entities;

import java.time.LocalDate;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "actor")
public class Actor {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private Long id;

	@Column(name = "nombre_real", length=50, nullable = false)
	private String nomReal;
	
	@Column(name = "nombre_artistico", length=50, nullable = false)
	private String nomArtistico;
	
	@Column(name = "fecha_nacimiento", length=50, nullable = false)
	private LocalDate fechaNac;

	@ManyToMany(fetch = FetchType.LAZY)
	@JoinTable(joinColumns = @JoinColumn(name = "actor", nullable = false),
	inverseJoinColumns = @JoinColumn(name = "pelicula", nullable = false))
	@JsonIgnore
	private Set<Pelicula> peliculas;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNomReal() {
		return nomReal;
	}

	public void setNomReal(String nomReal) {
		this.nomReal = nomReal;
	}

	public String getNomArtistico() {
		return nomArtistico;
	}

	public void setNomArtistico(String nomArtistico) {
		this.nomArtistico = nomArtistico;
	}

	public LocalDate getFechaNac() {
		return fechaNac;
	}

	public void setFechaNac(LocalDate fechaNac) {
		this.fechaNac = fechaNac;
	}

	public Set<Pelicula> getPeliculas() {
		return peliculas;
	}

	public void setPeliculas(Set<Pelicula> peliculas) {
		this.peliculas = peliculas;
	}	

}
