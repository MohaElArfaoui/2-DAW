package com.daw.service;

import org.springframework.stereotype.Service;

import com.daw.controller.EmpleadoDTO;
import com.daw.model.Credencial;
import com.daw.model.Departamento;
import com.daw.model.Empleado;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Service
@Transactional
public class TesterService {

	@PersistenceContext
	private EntityManager em;
	
	public Empleado crearEmpleado(EmpleadoDTO empleadoDTO) {

		Empleado empleado = new Empleado();
		empleado.setNombre(empleadoDTO.getNombre());
		empleado.setApellidos(empleadoDTO.getApellidos());
		empleado.setEmail(empleadoDTO.getEmail());
		empleado.setSalario(empleadoDTO.getSalario());
		empleado.setFechaContratacion(empleadoDTO.getFechaContratacion());
		
		Departamento departamento = findDepartamentoById(empleadoDTO.getDepartamentoId());
		empleado.setDepartamento(departamento);
		
		Credencial credencial = new Credencial();
		credencial.setCodigo(empleadoDTO.getCodigoCredencial());
		credencial.setFechaCaducidad(empleadoDTO.getFechaCaducidadCredencial());
		credencial.setActiva(empleadoDTO.getCredencialActiva());
		em.persist(credencial);
		
		empleado.setCredencial(credencial);
		
		em.persist(empleado);
		
		return empleado;
	}
	
	public Empleado modificarEmpleado(Long idEmpleado, EmpleadoDTO empleadoDTO) {

		Empleado empleado = findEmpleadoById(idEmpleado);
		empleado.setNombre(empleadoDTO.getNombre());
		empleado.setApellidos(empleadoDTO.getApellidos());
		empleado.setEmail(empleadoDTO.getEmail());
		empleado.setSalario(empleadoDTO.getSalario());
		empleado.setFechaContratacion(empleadoDTO.getFechaContratacion());
		
		Departamento departamento = findDepartamentoById(empleadoDTO.getDepartamentoId());
		empleado.setDepartamento(departamento);
		
		Credencial credencial = empleado.getCredencial();
		credencial.setCodigo(empleadoDTO.getCodigoCredencial());
		credencial.setFechaCaducidad(empleadoDTO.getFechaCaducidadCredencial());
		credencial.setActiva(empleadoDTO.getCredencialActiva());
		em.persist(credencial);
		
		em.persist(empleado);
		
		return empleado;
	}
	
	public void eliminarEmpleado(Long idEmpleado) {

		Empleado empleado = findEmpleadoById(idEmpleado);	
		Credencial credencial = empleado.getCredencial();		
		em.remove(empleado);
		em.remove(credencial);
		
	}

	private Departamento findDepartamentoById(Long departamentoId) {
		TypedQuery<Departamento> query = em.createQuery("SELECT d FROM Departamento d WHERE d.id = :id", Departamento.class);
		query.setParameter("id", departamentoId);
		return query.getSingleResult();
	}

	private Empleado findEmpleadoById(Long empleadoId) {
		TypedQuery<Empleado> query = em.createQuery("SELECT d FROM Empleado d WHERE d.id = :id", Empleado.class);
		query.setParameter("id", empleadoId);
		return query.getSingleResult();
	}

	
}
