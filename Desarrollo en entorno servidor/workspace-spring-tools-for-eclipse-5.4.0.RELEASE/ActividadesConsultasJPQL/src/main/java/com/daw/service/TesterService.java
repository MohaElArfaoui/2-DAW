package com.daw.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.daw.model.Ciudad;
import com.daw.model.Hobby;
import com.daw.model.Persona;
import com.daw.repository.TesterRepository;

@Service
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

	public List<Persona> findAllPersonasByFechaNacimiento(LocalDate desde, LocalDate hasta) {
		return trepositorio.findAllPersonasByFechaNacimiento(desde, hasta);
	}
	
	public List<Persona> findAllPersonasConOperador() {
		return trepositorio.findAllPersonasConOperador();
	}
	
	public List<Persona> findAllPersonasSinHobbies() {
		return trepositorio.findAllPersonasSinHobbies();
	}
	
	public List<Persona> findAllPersonasHobbyFutbol() {
		return trepositorio.findAllPersonasHobbyFutbol();
	}

	public List<Hobby> findAllHobbies() {
		return trepositorio.findAllHobbies();
	}
	
	public Hobby findHobbyMasHabitual() {
		return trepositorio.findHobbyMasHabitual();
	}
	
}
