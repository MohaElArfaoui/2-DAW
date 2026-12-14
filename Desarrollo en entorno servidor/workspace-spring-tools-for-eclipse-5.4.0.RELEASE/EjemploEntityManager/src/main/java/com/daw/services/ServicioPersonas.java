package com.daw.services;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.daw.controllers.dtos.CiudadDTO;
import com.daw.controllers.dtos.PersonaDTO;
import com.daw.datamodel.entity.Ciudad;
import com.daw.datamodel.entity.Direccion;
import com.daw.datamodel.entity.Hobby;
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
		
		Ciudad ciudad = buscarCiudadPorId(personaDTO.getIdCiudad());
		persona.setCiudad(ciudad);
		
		Direccion direccion = crearDireccion(personaDTO.getDireccion());
		persona.setDireccion(direccion);
		
		for (Long idHobby : personaDTO.getHobbies()) {
			Hobby hobby = buscarHobbyPorId(idHobby);
			hobby.getPersonas().add(persona);
		}	
				
		em.persist(persona);
		
		personaDTO.setId(persona.getId());
		
		return personaDTO;
	}
	
	private Hobby buscarHobbyPorId(Long idHobby) {
		TypedQuery<Hobby> query = em.createQuery("SELECT h FROM Hobby h WHERE h.id = :id_hobby", Hobby.class);
		query.setParameter("id_hobby", idHobby);
		return query.getSingleResult();
	}

	private Direccion crearDireccion(String direccion) {
		Direccion dir = new Direccion();
		dir.setDescripcion(direccion);
		em.persist(dir);
		return dir;
	}

	private Ciudad buscarCiudadPorId(Long idCiudad) {
		TypedQuery<Ciudad> query = em.createQuery("SELECT c FROM Ciudad c WHERE c.id = :id_ciudad", Ciudad.class);
		query.setParameter("id_ciudad", idCiudad);
		return query.getSingleResult();
	}

	public List<PersonaDTO> buscarPersonas(){
		
		TypedQuery<Persona> query = em.createNamedQuery("busquedaPorCiudad", Persona.class);
		
		query.setParameter("parametro", "SVQ");
		query.setParameter("parametro2", "MAD");
				
		List<Persona> resultados = query.getResultList(); 
		List<PersonaDTO> res = new ArrayList<PersonaDTO>();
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
		Query query = em.createNativeQuery("SELECT * FROM ciudad", Ciudad.class);
		List<Ciudad> resultados = query.getResultList(); 
		List<CiudadDTO> res = new ArrayList<CiudadDTO>();
		for (Ciudad ciudad : resultados) {
			CiudadDTO cdto = new CiudadDTO();
			cdto.setId(ciudad.getId());
			cdto.setCodigo(ciudad.getCodigo());
			cdto.setNombre(ciudad.getNombre());
			res.add(cdto);
		}
		return res;
	}
	
	public PersonaDTO modificarPersona(Long idPersona, PersonaDTO personaDTO) {
		Persona persona = buscarPersonaPorId(idPersona);
		persona.setNombre(personaDTO.getNombre());
		persona.setApellidos(personaDTO.getApellidos());
		persona.setFechaNacimiento(personaDTO.getFechaNacimiento());
		
		Ciudad ciudad = buscarCiudadPorId(personaDTO.getIdCiudad());
		persona.setCiudad(ciudad);
				
		em.merge(persona);
		
		personaDTO.setId(persona.getId());
		
		return personaDTO;
	}

	private Persona buscarPersonaPorId(Long idPersona) {
		TypedQuery<Persona> query = em.createQuery("SELECT p FROM Persona p WHERE p.id = :id_persona", Persona.class);
		query.setParameter("id_persona", idPersona);
		return query.getSingleResult();
	}
	

}
