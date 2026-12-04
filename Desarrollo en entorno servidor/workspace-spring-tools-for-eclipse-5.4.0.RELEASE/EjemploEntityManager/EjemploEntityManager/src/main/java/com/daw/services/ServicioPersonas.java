package com.daw.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.daw.controllers.dtos.BuscarPersonasDTO;
import com.daw.controllers.dtos.CiudadDTO;
import com.daw.controllers.dtos.PersonaDTO;
import com.daw.datamodel.entity.Ciudad;
import com.daw.datamodel.entity.Persona;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class ServicioPersonas {
	
	@PersistenceContext
	private EntityManager em;
	
	public PersonaDTO crearPersona(PersonaDTO personaDTO) {
		Persona persona = new Persona();
		persona.setNombre(personaDTO.getNombre());
		persona.setApellidos(personaDTO.getApellidos());
		persona.setFechaNacimiento(personaDTO.getFechaNacimiento());
		
		em.persist(persona);
		
		personaDTO.setId(persona.getId());
		
		return personaDTO;
	}
	
	public List<PersonaDTO> buscarPersonas(){
		String jpql="SELECT p FROM Persona p LEFT JOIN FETCH p.ciudad c";
		
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class); 		
		List<PersonaDTO> res = new ArrayList<PersonaDTO>();
		List<Persona> resultados = query.getResultList(); 
		for (Persona persona : resultados) {
			PersonaDTO pdto = new PersonaDTO();
			pdto.setId(persona.getId());
			pdto.setNombre(persona.getNombre());
			pdto.setApellidos(persona.getApellidos());
			pdto.setFechaNacimiento(persona.getFechaNacimiento());
			res.add(pdto);
		}
		return res;
	}
	
	public List<CiudadDTO> buscarTodasLasCiudades() {
		//Consultas nativa
	Query query=em.createNativeQuery("SELECT * FROM ciudad", Ciudad.class); //Pones el nombre de lo queestas buscando, di fuera un id se pondria Long.class
		@SuppressWarnings("unchecked")
		List<Ciudad> resultados = query.getResultList(); 
		List<CiudadDTO> res = new ArrayList<CiudadDTO>();
		for (Ciudad ciudad : resultados) {
			CiudadDTO cdto = new CiudadDTO();
			cdto.setId(ciudad.getId());
			cdto.setNombre(ciudad.getNombre());
			cdto.setCodigo(ciudad.getCodigo());
			res.add(cdto);
		}
		return res;
	}
	
	

}
