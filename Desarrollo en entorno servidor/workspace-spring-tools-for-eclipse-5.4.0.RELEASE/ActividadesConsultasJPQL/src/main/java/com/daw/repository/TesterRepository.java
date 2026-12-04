package com.daw.repository;

import java.time.LocalDate;
import java.util.List;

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
	
	// 2. Ciudades ordenadas por nombre descendente
	public List<Ciudad> findAllCiudadesOrderByName() {
	    String jpql = "SELECT c FROM Ciudad c ORDER BY c.nombre DESC";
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
	    String jpql = "SELECT p FROM Persona p WHERE p.ciudad.codigo = :codigo";
	    TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
	    query.setParameter("codigo", ciudadKey);
	    return query.getResultList();
	}
	
	// 6. Personas nacidas entre dos fechas
	public List<Persona> findAllPersonasByFechaNacimiento(LocalDate desde, LocalDate hasta) {
	    String jpql = "SELECT p FROM Persona p WHERE p.birthDate BETWEEN :desde AND :hasta";
	    TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
	    query.setParameter("desde", desde);
	    query.setParameter("hasta", hasta);
	    return query.getResultList();
	}
	
	// 7. Personas que tienen operador asociado
	public List<Persona> findAllPersonasConOperador() {
	    String jpql = "SELECT p FROM Persona p WHERE p.operador IS NOT NULL";
	    TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
	    return query.getResultList();
	}
	public List<Persona> findAllPersonasSinHobbies() {
	    String jpql = "SELECT p FROM Persona p WHERE p.hobbies IS EMPTY";
	    TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
	    return query.getResultList();
	}
	
	public List<Persona> findAllPersonasHobbyFutbol() {
	    String jpql = "SELECT ps FROM Persona ps LEFT JOIN FETCH ps.hobbies hs WHERE hs.descripcion = :hobby";
	    TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
	    query.setParameter("hobby", "futbol");
	    return query.getResultList();
	}
	
	public List<Hobby> findAllHobbies() {
	    String jpql = "SELECT h FROM Hobby h";
	    TypedQuery<Hobby> query = em.createQuery(jpql, Hobby.class);
	    return query.getResultList();
	}
	
	public Hobby findHobbyMasHabitual() {
	    String jpql = "SELECT h FROM Hobby h  "
	                + " ORDER BY SIZE(h.personas) DESC"; //Devuelve una lista de hobbies
	    TypedQuery<Hobby> query = em.createQuery(jpql, Hobby.class);
	    query.setMaxResults(1);//Cogemos el primer resultado
	    return query.getSingleResult();
	}
}
