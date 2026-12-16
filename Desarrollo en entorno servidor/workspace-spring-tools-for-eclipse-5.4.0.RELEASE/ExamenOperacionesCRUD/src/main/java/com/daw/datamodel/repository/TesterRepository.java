package com.daw.datamodel.repository;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Repository;

import com.daw.datamodel.entities.Actor;
import com.daw.datamodel.entities.Alquiler;
import com.daw.datamodel.entities.Categoria;
import com.daw.datamodel.entities.Copia;
import com.daw.datamodel.entities.Formato;
import com.daw.datamodel.entities.Pelicula;
import com.daw.datamodel.entities.Socio;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;

@Repository
public class TesterRepository {

	@PersistenceContext
	private EntityManager em;

	public List<Actor> findAllActor() {
		String jpql="SELECT a FROM Actor a ORDER BY a.fechaNac ASC";
		TypedQuery<Actor> query = em.createQuery(jpql, Actor.class);
		return query.getResultList();
	}

	public List<Pelicula> findPeliculaTextoCiudad() {
		String jpql="SELECT p FROM Pelicula p WHERE LOWER(p.nombre) LIKE LOWER('%ciudad%')";
		TypedQuery<Pelicula> query=em.createQuery(jpql, Pelicula.class);
		return query.getResultList();
	}

	public Long findPeliculaCarlosAreces() {
		String jpql ="SELECT COUNT(p) FROM Pelicula p JOIN p.actores a WHERE a.nomArtistico= 'Carlos Areces'";
		TypedQuery<Long> query = em.createQuery(jpql, Long.class);
		return query.getSingleResult();
	}

	public List<Pelicula> findPeliculaTerrorFormatoVHS() {
		String jpql="SELECT p FROM Pelicula p JOIN p.categoria c JOIN p.copias co JOIN co.formato f WHERE f.descripcion= 'VHS' AND c.descripcion='Terror'";
		TypedQuery<Pelicula> query = em.createQuery(jpql, Pelicula.class);
		return query.getResultList();
	}

	public List<Actor> findActorRequisitoFecha(LocalDate fecha) {
		String jpql= "SELECT a FROM Actor a WHERE a.fechaNac< :fecha ORDER BY a.nomReal ASC, a.nomArtistico ASC, a.fechaNac ASC";
		TypedQuery<Actor> query = em.createQuery(jpql, Actor.class);
		query.setParameter("fecha", fecha);
		return query.getResultList();
	}
	public List<Pelicula> findPeliculasAlquiladasEntreFechasYComedia(LocalDate fechaInicioAlquiler, LocalDate fechaFinalAlquiler) {
		String jpql= "SELECT p FROM Pelicula p JOIN p.copias co JOIN co.alquileres al JOIN p.categoria ca  WHERE al.fechaInicio BETWEEN :fechaInicioAlquiler AND :fechaFinalAlquiler AND ca.descripcion='Comedia' "
				+ "ORDER BY al.fechaInicio DESC, p.nombre ASC";
		TypedQuery<Pelicula> query = em.createQuery(jpql, Pelicula.class);
		query.setParameter("fechaInicioAlquiler", fechaInicioAlquiler);
		query.setParameter("fechaFinalAlquiler", fechaFinalAlquiler);
		return query.getResultList();
	}
	
	public Actor findActorConMasPeliculas() {
	    String jpql = "SELECT a FROM Actor a ORDER BY SIZE(a.peliculas) DESC";
	    TypedQuery<Actor> query = em.createQuery(jpql, Actor.class);
	    query.setMaxResults(1);
	    return query.getSingleResult();
	}
	
	public Long countCopiasDVDAlquiladas() {
	    String jpql = "SELECT COUNT(c) FROM Copia c JOIN c.formato f "
	                + "WHERE f.descripcion = 'DVD' AND c.alquileres IS NOT EMPTY";
	    TypedQuery<Long> query = em.createQuery(jpql, Long.class);
	    return query.getSingleResult();
	}
	
	public List<Socio> findSociosSinComedia() {
	    String jpql = "SELECT s FROM Socio s WHERE s.id NOT IN ("
	                + "SELECT al.socio.id FROM Alquiler al JOIN al.copia co JOIN co.pelicula p JOIN p.categoria ca "
	                + "WHERE ca.descripcion = 'Comedia')";
	    TypedQuery<Socio> query = em.createQuery(jpql, Socio.class);
	    return query.getResultList();
	}
	
	public Boolean existeSocioBlurayJulianLopez() {
	    String jpql = "SELECT COUNT(al) FROM Alquiler al JOIN al.copia co JOIN co.formato f "
	                + "JOIN co.pelicula p JOIN p.actores a "
	                + "WHERE f.descripcion = 'Blu-ray' AND a.nomReal = 'Julián López'";
	    TypedQuery<Long> query = em.createQuery(jpql, Long.class);
	    return query.getSingleResult() > 0;
	}

	// ---------- Métodos auxiliares ----------
	private Actor findActorByNomArtistico(String nomArtistico) {
	    TypedQuery<Actor> query = em.createQuery("SELECT a FROM Actor a WHERE a.nomArtistico = :nom", Actor.class);
	    query.setParameter("nom", nomArtistico);
	    return query.getSingleResult();
	}

	private Categoria findCategoriaByDescripcion(String descripcion) {
	    TypedQuery<Categoria> query = em.createQuery("SELECT c FROM Categoria c WHERE c.descripcion = :desc", Categoria.class);
	    query.setParameter("desc", descripcion);
	    return query.getSingleResult();
	}

	private Formato findFormatoByDescripcion(String descripcion) {
	    TypedQuery<Formato> query = em.createQuery("SELECT f FROM Formato f WHERE f.descripcion = :desc", Formato.class);
	    query.setParameter("desc", descripcion);
	    return query.getSingleResult();
	}

	private Pelicula findPeliculaByCodigo(String codigo) {
	    TypedQuery<Pelicula> query = em.createQuery("SELECT p FROM Pelicula p WHERE p.codigo = :codigo", Pelicula.class);
	    query.setParameter("codigo", codigo);
	    return query.getSingleResult();
	}

	// ---------- 1. Crear actor ----------
	public Actor crearActor(String nombreReal, String nombreArtistico, LocalDate fechaNacimiento) {
	    Actor actor = new Actor();
	    actor.setNomReal(nombreReal);
	    actor.setNomArtistico(nombreArtistico);
	    actor.setFechaNac(fechaNacimiento);
	    em.persist(actor);
	    return actor;
	}

	// ---------- 2. Crear película con dos actores existentes ----------
	public Pelicula crearPelicula(String codigo, String nombre, Integer duracion, String categoria,
	                              String nombreArtisticoActor1, String nombreArtisticoActor2) {
	    Pelicula pelicula = new Pelicula();
	    pelicula.setCodigo(codigo);
	    pelicula.setNombre(nombre);
	    pelicula.setDuracion(duracion);
	    pelicula.setCategoria(findCategoriaByDescripcion(categoria));
	    em.persist(pelicula);

	    Actor actor1 = findActorByNomArtistico(nombreArtisticoActor1);
	    Actor actor2 = findActorByNomArtistico(nombreArtisticoActor2);

	    // Actor es el lado propietario (@JoinTable): hay que añadir la película en el actor
	    actor1.getPeliculas().add(pelicula);
	    actor2.getPeliculas().add(pelicula);

	    // Lado inverso, para que el JSON de respuesta muestre los actores
	    Set<Actor> actores = new HashSet<>();
	    actores.add(actor1);
	    actores.add(actor2);
	    pelicula.setActores(actores);

	    return pelicula;
	}

	// ---------- 3. Modificar película: un actor más y +20 minutos ----------
	public Pelicula modificarPelicula(Long id, String nombreArtisticoNuevoActor) {
	    Pelicula pelicula = em.find(Pelicula.class, id);
	    Actor actor = findActorByNomArtistico(nombreArtisticoNuevoActor);

	    actor.getPeliculas().add(pelicula);      // lado propietario
	    pelicula.getActores().add(actor);        // lado inverso
	    pelicula.setDuracion(pelicula.getDuracion() + 20);

	    return pelicula;                          // gestionada: se guarda sola al terminar la transacción
	}

	// ---------- 4. Crear copia ----------
	public Copia crearCopia(String estado, Integer numero, String codigoPelicula, String formato) {
	    Copia copia = new Copia();
	    copia.setEstado(estado);
	    copia.setNro(numero);
	    copia.setPelicula(findPeliculaByCodigo(codigoPelicula));
	    copia.setFormato(findFormatoByDescripcion(formato));
	    em.persist(copia);
	    return copia;
	}

	// ---------- 5. Eliminar copia CON cascade ----------
	public void eliminarCopia(Long id) {
	    Copia copia = em.find(Copia.class, id);
	    em.remove(copia);                         // el CascadeType.REMOVE borra sus alquileres
	}

	// ---------- 6. Eliminar película SIN cascade ----------
	public void eliminarPelicula(Long id) {
	    Pelicula pelicula = em.find(Pelicula.class, id);

	    // Borrar a mano alquileres y copias
	    for (Copia copia : pelicula.getCopias()) {
	        for (Alquiler alquiler : copia.getAlquileres()) {
	            em.remove(alquiler);
	        }
	        em.remove(copia);
	    }

	    // Quitar la película de cada actor (borra las filas de la tabla intermedia)
	    for (Actor actor : pelicula.getActores()) {
	        actor.getPeliculas().remove(pelicula);
	    }

	    em.remove(pelicula);
	}
}
