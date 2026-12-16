package com.daw.repository;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.daw.controller.dto.CiudadDTO;
import com.daw.controller.dto.CrearPersonaDTO;
import com.daw.controller.dto.ModificarPersonaDTO;
import com.daw.model.Ciudad;
import com.daw.model.Cuenta;
import com.daw.model.Direccion;
import com.daw.model.Hobby;
import com.daw.model.Operador;
import com.daw.model.Persona;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
public class TesterRepository {

	@PersistenceContext
	private EntityManager em;

	public List<Ciudad> findAllCiudades() {
		String jpql = "SELECT cs FROM Ciudad cs";
		TypedQuery<Ciudad> query = em.createQuery(jpql, Ciudad.class);
		return query.getResultList();		
	}
	
	public List<Ciudad> findAllCiudadesOrderByName() {
		String jpql = "SELECT cs FROM Ciudad cs ORDER BY cs.descripcion DESC";
		TypedQuery<Ciudad> query = em.createQuery(jpql, Ciudad.class);
		return query.getResultList();
	}
	
	public Ciudad findCiudadByKey(String key) {
		String jpql = "SELECT cs FROM Ciudad cs WHERE cs.codigo = :codigoCiudad";
		TypedQuery<Ciudad> query = em.createQuery(jpql, Ciudad.class);
		query.setParameter("codigoCiudad", key);
		return query.getSingleResult();
	}
	
	public List<Persona> findAllPersonas() {
		String jpql = "SELECT ps FROM Persona ps";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		return query.getResultList();		
	}
	
	public List<Persona> findAllPersonasByCiudad(String ciudadKey) {
		String jpql = "SELECT ps FROM Persona ps "
				+ "LEFT JOIN FETCH ps.ciudad c "
				+ "WHERE c.codigo = :codigoCiudad";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		query.setParameter("codigoCiudad", ciudadKey);
		return query.getResultList();	
	}

	public List<Persona> findAllPersonasByFechaNacimiento(Date fechaDesde, Date fechaHasta) {
		String jpql = "SELECT ps FROM Persona ps "
				+ " WHERE ps.fechaNacimiento BETWEEN :fechaDesde AND :fechaHasta ";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		query.setParameter("fechaDesde", fechaDesde);
		query.setParameter("fechaHasta", fechaHasta);
		return query.getResultList();
	}
	
	public List<Persona> findAllPersonasConOperador() {
		String jpql = "SELECT ps FROM Persona ps "
				+ " WHERE ps.operador IS NOT NULL ";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		return query.getResultList();
	}
	
	public List<Persona> findAllPersonasSinHobbies() {
		String jpql = "SELECT ps FROM Persona ps "
				+ " WHERE SIZE(ps.hobbies) = 0";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		return query.getResultList();
	}
	
	public List<Persona> findAllPersonasHobbyFutbol(String futbol) {
		String jpql = "SELECT ps FROM Persona ps "
				+ " LEFT JOIN FETCH ps.hobbies hs "
				+ " WHERE hs.descripcion = :futbol ";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		query.setParameter("futbol", futbol);
		return query.getResultList();
	}

	public List<Hobby> findAllHobbies() {
		String jpql = "SELECT h FROM Hobby h";
		TypedQuery<Hobby> query = em.createQuery(jpql, Hobby.class);
		return query.getResultList();	
	}
	
	public Hobby findHobbyMasHabitual() {
		String jpql = "SELECT h FROM Hobby h "
				+ " ORDER BY SIZE(h.personas) DESC ";
		TypedQuery<Hobby> query = em.createQuery(jpql, Hobby.class);
		query.setMaxResults(1);
		return query.getSingleResult();
	}

	public List<Persona> findPersonasEnCadizOCordoba() {
		String [] ciudades = {"CAD", "COR"};
		String jpql = "SELECT p FROM Persona p "
				+ " LEFT JOIN p.ciudad c "
				+ " WHERE c.codigo IN (:ciudades) ";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		query.setParameter("ciudades", ciudades);
		return query.getResultList();
	}

	public Persona findPersonasConMasEdad() {
		String jpql = " SELECT p FROM Persona p "
				+ " ORDER BY p.fechaNacimiento ASC ";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		query.setMaxResults(1);
		return query.getSingleResult();
	}

	public Persona findPersonasDeSevillaConDosDirecciones() {
		String jpql = " SELECT p FROM Persona p "
				+ " LEFT JOIN p.ciudad c "
				+ " WHERE c.codigo = :sevilla "
				+ " AND SIZE(p.direcciones) = 2 ";
		TypedQuery<Persona> query = em.createQuery(jpql, Persona.class);
		query.setParameter("sevilla", "SEV");
		query.setMaxResults(1);
		return query.getSingleResult();
	}

	public List<Ciudad> findCiudadesHabitadas() {
		String jpql = " SELECT c FROM Ciudad c "
				+ " WHERE c.personas IS NOT EMPTY ";
		TypedQuery<Ciudad> query = em.createQuery(jpql, Ciudad.class);
		return query.getResultList();
	}

	public Ciudad crearCiudad(CiudadDTO ciudadDTO) {
		Ciudad ciudad = new Ciudad(ciudadDTO.getCodigo(), ciudadDTO.getDescripcion());
		em.persist(ciudad);
		return ciudad;
	}

	public Ciudad modificarCiudad(String codigo, CiudadDTO ciudadDTO) {
		Ciudad ciudad = findCiudadByKey(codigo);
		ciudad.setCodigo(ciudadDTO.getCodigo());
		ciudad.setDescripcion(ciudadDTO.getDescripcion());
		em.merge(ciudad);
		return ciudad;
	}

	public void eliminarCiudad(Long idCiudad) {
		Ciudad ciudad = findCiudadById(idCiudad);
		em.remove(ciudad);
	}

	private Ciudad findCiudadById(Long idCiudad) {
		String jpql = "SELECT cs FROM Ciudad cs WHERE cs.id = :idCiudad";
		TypedQuery<Ciudad> query = em.createQuery(jpql, Ciudad.class);
		query.setParameter("idCiudad", idCiudad);
		return query.getSingleResult();
	}
	
	public Persona crearPersona(CrearPersonaDTO personaDTO) {
		Persona persona = new Persona();
		persona.setNombre(personaDTO.getNombre());
		persona.setApellido1(personaDTO.getApellido1());
		persona.setApellido2(personaDTO.getApellido2());
		persona.setFechaNacimiento(personaDTO.getFechaNacimiento()); 
		persona.setPeso(personaDTO.getPeso()); 
		persona.setAltura(personaDTO.getAltura());
		Ciudad ciudad = findCiudadById(personaDTO.getIdCiudad());
		persona.setCiudad(ciudad);
	
		em.persist(persona);
		
		Operador operador= new Operador();
		operador.setUsuario(personaDTO.getUsuarioOperador());
		operador.setClave(personaDTO.getClaveOperador());
		persona.setOperador(operador);
		
		em.persist(operador);
		
		ArrayList<Direccion> direcciones = new ArrayList<>();
		Direccion direccion1 = new Direccion();
		direccion1.setDescripcion(personaDTO.getDireccion1());
		direccion1.setPersona(persona);
		em.persist(direccion1);
		
		Direccion direccion2= new Direccion();
		direccion2.setDescripcion(personaDTO.getDireccion2());
		direccion2.setPersona(persona);
		em.persist(direccion2);
		direcciones.add(direccion1);
		direcciones.add(direccion2);
		
		ArrayList<Hobby> hobbies = new ArrayList<>();
		Hobby hobby1 = findHobbyPorId(personaDTO.getIdHobby1());
		Hobby hobby2 = findHobbyPorId(personaDTO.getIdHobby2());
		hobbies.add(hobby1);
		hobbies.add(hobby2);
		persona.setHobbies(hobbies);
		
		
		return persona;
	}

	private Hobby findHobbyPorId(Long idHobby) {
		String jpql= "SELECT h FROM Hobby h WHERE h.id= :idHobby";
		TypedQuery<Hobby> query=em.createQuery(jpql, Hobby.class);
		query.setParameter("idHobby", idHobby);
		return query.getSingleResult();
	}

	public void eliminarPersona(Long idPersona) {
		String jpql = "SELECT p FROM Persona p WHERE p.id= :idPersona";
		TypedQuery<Persona> query= em.createQuery(jpql, Persona.class);
		query.setParameter("idPersona", idPersona);
		Persona persona= query.getSingleResult();
		
		for (Direccion direccion : persona.getDirecciones()) {
			em.remove(direccion);
		}
		for (Cuenta cuenta : persona.getCuentas()) {
			em.remove(cuenta);
		}
		
		em.remove(persona);
		Operador operador= persona.getOperador();
		em.remove(operador);
	}



	private Persona findPersonaById(Long idPersona) {
		String jpql="SELECT p FROM Persona p WHERE p.id= :idPersona";
		TypedQuery<Persona> query= em.createQuery(jpql, Persona.class);
		query.setParameter("idPersona", idPersona);	
		return query.getSingleResult();
	}

	public void modificarPersona(Long idPersona, ModificarPersonaDTO modificarPersonaDTO) {
		Persona persona= findPersonaById(idPersona);
		Ciudad ciudad = findCiudadById(modificarPersonaDTO.getIdCiudad());
		persona.setNombre(modificarPersonaDTO.getNombre());
		persona.setFechaNacimiento(modificarPersonaDTO.getFechaNacimiento());
		persona.getDirecciones().get(1).setDescripcion(modificarPersonaDTO.getDireccion2());
		persona.getOperador().setClave(modificarPersonaDTO.getClaveOperador());
		persona.setCiudad(ciudad);
		
		em.merge(persona);
	}
}
