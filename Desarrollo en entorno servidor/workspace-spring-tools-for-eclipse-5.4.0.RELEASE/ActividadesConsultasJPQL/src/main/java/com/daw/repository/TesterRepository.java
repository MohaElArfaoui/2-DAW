package com.daw.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.daw.model.Ciudad;
import com.daw.model.Hobby;
import com.daw.model.Persona;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
public class TesterRepository {

	@PersistenceContext
	private EntityManager em;
	
	// Utilizamos query.getResutList para varias o query.singleResult para una
	
	public List<Ciudad> findAllCiudades() {
		String jpql= "SELECT cs FROM Ciudad cs";
		TypedQuery<Ciudad> query = em.createQuery(jpql, Ciudad.class);
		
		return query.getResultList();
	}
	
	public List<Ciudad> findAllCiudadesOrderByName() {
		String jpql= "SELECT cs FROM Ciudad cs ORDER BY cs.descripcion DESC";
		TypedQuery<Ciudad> query = em.createQuery(jpql, Ciudad.class);
		
		return query.getResultList();	
	}
	
	public Ciudad findCiudadByKey(String key) {
		String  jpql="SELECT cs FROM Ciudad cs WHERE cs.codigo = :codigo";
		TypedQuery<Ciudad> query = em.createQuery(jpql, Ciudad.class);
		
		query.setParameter("codigo", key);
		
		return query.getSingleResult();	
	}
	
	public List<Persona> findAllPersonas() {
		String jpql= "SELECT p FROM Persona p";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		
		return query.getResultList();
	}
	
	public List<Persona> findAllPersonasByCiudad(String ciudadKey) {
		String jpql="SELECT p FROM Persona p WHERE ciudad = :ciudadKey";
		TypedQuery<Persona> query= em.createQuery(jpql, Persona.class);
		query.setParameter("ciudad", ciudadKey);
		
		return query.getResultList();
	}

	public List<Persona> findAllPersonasByFechaNacimiento() {
		
	}
	
	public List<Persona> findAllPersonasConOperador() {
		
	}
	
	public List<Persona> findAllPersonasSinHobbies() {
		
	}
	
	public List<Persona> findAllPersonasHobbyFutbol() {
		
	}

	public List<Hobby> findAllHobbies() {
		
	}
	
	public Hobby findHobbyMasHabitual() {
		
	}

}
