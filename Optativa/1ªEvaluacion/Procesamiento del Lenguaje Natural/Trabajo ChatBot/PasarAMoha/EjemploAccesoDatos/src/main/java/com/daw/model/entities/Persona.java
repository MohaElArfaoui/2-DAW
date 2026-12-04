package com.daw.model.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="person") // schema y index no lo utilizamos.
public class Persona {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY) // Estrategia de autogenerar el id delengado su creacion. GenerationType= Identity y Sequence son las unicas que necesitamos
	private Long id;
}
