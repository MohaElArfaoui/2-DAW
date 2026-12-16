package com.daw.service;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.daw.controller.dto.CiudadDTO;
import com.daw.controller.dto.CrearPersonaDTO;
import com.daw.controller.dto.ModificarPersonaDTO;
import com.daw.model.Ciudad;
import com.daw.model.Hobby;
import com.daw.model.Persona;
import com.daw.repository.TesterRepository;

import jakarta.transaction.Transactional;
import jakarta.validation.constraints.NotNull;

@Service
@Transactional
public class TesterService {
	
	@Autowired 
	private TesterRepository trepositorio;
	
	public List<Ciudad> findAllCiudades() {
		return trepositorio.findAllCiudades();
	}
	
	public List<Ciudad> findAllCiudadesOrderByName() {
		return trepositorio.findAllCiudadesOrderByName();
	}
	
	public Ciudad findCiudadByKey(String key) {
		return trepositorio.findCiudadByKey(key);
	}
	
	public List<Persona> findAllPersonas() {
		return trepositorio.findAllPersonas();
	}
	
	public List<Persona> findAllPersonasByCiudad(String ciudadKey) {
		return trepositorio.findAllPersonasByCiudad(ciudadKey);
	}

	public List<Persona> findAllPersonasByFechaNacimiento(Date fechaDesde, Date fechaHasta) {
		return trepositorio.findAllPersonasByFechaNacimiento(fechaDesde, fechaHasta);
	}
	
	public List<Persona> findAllPersonasConOperador() {
		return trepositorio.findAllPersonasConOperador();
	}
	
	public List<Persona> findAllPersonasSinHobbies() {
		return trepositorio.findAllPersonasSinHobbies();
	}
	
	public List<Persona> findAllPersonasHobbyFutbol(String futbol) {
		return trepositorio.findAllPersonasHobbyFutbol(futbol);
	}

	public List<Hobby> findAllHobbies() {
		return trepositorio.findAllHobbies();
	}
	
	public Hobby findHobbyMasHabitual() {
		return trepositorio.findHobbyMasHabitual();
	}

	public List<Persona> findPersonasEnCadizOCordoba() {
		return trepositorio.findPersonasEnCadizOCordoba();
	}

	public Persona findPersonasConMasEdad() {
		return trepositorio.findPersonasConMasEdad();
	}

	public Persona findPersonasDeSevillaConDosDirecciones() {
		return trepositorio.findPersonasDeSevillaConDosDirecciones();
	}

	public List<Ciudad> findCiudadesHabitadas() {
		return trepositorio.findCiudadesHabitadas();
	}

	public Ciudad crearCiudad(CiudadDTO ciudadDTO) {
		return trepositorio.crearCiudad(ciudadDTO);
	}

	public Ciudad modificarCiudad(String codigo, CiudadDTO ciudadDTO) {
		return trepositorio.modificarCiudad(codigo, ciudadDTO);
	}

	public void eliminarCiudad(Long idCiudad) {
		trepositorio.eliminarCiudad(idCiudad);
	}
	
	public Persona crearPersonaDTO(CrearPersonaDTO crearPersonaDTO) {
		return trepositorio.crearPersona(crearPersonaDTO);
	}

	public void eliminarPersona(Long idPersona) {
		trepositorio.eliminarPersona(idPersona);

	}

	public void modificarPersona(Long idPersona, ModificarPersonaDTO modificarPersonaDTO) {
		trepositorio.modificarPersona(idPersona, modificarPersonaDTO);
		
	}
}
