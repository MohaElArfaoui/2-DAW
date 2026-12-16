package com.daw.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.daw.datamodel.entities.Actor;
import com.daw.datamodel.entities.Copia;
import com.daw.datamodel.entities.Pelicula;
import com.daw.datamodel.entities.Socio;
import com.daw.datamodel.repository.TesterRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class TesterService {
	
	@Autowired
	private TesterRepository trepositorio;
	
	public List<Actor> findAllActor() {
		return trepositorio.findAllActor();
	}
	public List<Pelicula> findPeliculaTextoCiudad( ) {
		return trepositorio.findPeliculaTextoCiudad();
	}

	public Long findPeliculaCarlosAreces() {
		return trepositorio.findPeliculaCarlosAreces();
	}
	public List<Pelicula> findPeliculaTerrorFormatoVHS() {
		return trepositorio.findPeliculaTerrorFormatoVHS();
	}

	
	public List<Actor> findActorRequisitoFecha(LocalDate fecha) {
		return trepositorio.findActorRequisitoFecha(fecha);
	}
	public List<Pelicula> findPeliculasAlquiladasEntreFechasYComedia(LocalDate fechaInicioAlquiler, LocalDate fechaFinalAlquiler) {
		return trepositorio.findPeliculasAlquiladasEntreFechasYComedia(fechaInicioAlquiler, fechaFinalAlquiler);
	}

	public Actor findActorConMasPeliculas() {
	    return trepositorio.findActorConMasPeliculas();
	}

	public Long countCopiasDVDAlquiladas() {
	    return trepositorio.countCopiasDVDAlquiladas();
	}

	public List<Socio> findSociosSinComedia() {
	    return trepositorio.findSociosSinComedia();
	}

	public Boolean existeSocioBlurayJulianLopez() {
	    return trepositorio.existeSocioBlurayJulianLopez();
	}
	
	public Actor crearActor(String nombreReal, String nombreArtistico, LocalDate fechaNacimiento) {
	    return trepositorio.crearActor(nombreReal, nombreArtistico, fechaNacimiento);
	}

	public Pelicula crearPelicula(String codigo, String nombre, Integer duracion, String categoria,
	                              String nombreArtisticoActor1, String nombreArtisticoActor2) {
	    return trepositorio.crearPelicula(codigo, nombre, duracion, categoria, nombreArtisticoActor1, nombreArtisticoActor2);
	}

	public Pelicula modificarPelicula(Long id, String nombreArtisticoNuevoActor) {
	    return trepositorio.modificarPelicula(id, nombreArtisticoNuevoActor);
	}

	public Copia crearCopia(String estado, Integer numero, String codigoPelicula, String formato) {
	    return trepositorio.crearCopia(estado, numero, codigoPelicula, formato);
	}

	public void eliminarCopia(Long id) {
	    trepositorio.eliminarCopia(id);
	}

	public void eliminarPelicula(Long id) {
	    trepositorio.eliminarPelicula(id);
	}

	
}
