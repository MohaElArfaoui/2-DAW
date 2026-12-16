package com.daw.model;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "persona")
public class Persona {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY) 
    @Column(name = "ID")
	private Long id;

	@Column(name = "NOMBRE")
	private String nombre;

	@Column(name = "APELLIDO1")
	private String apellido1;

	@Column(name = "APELLIDO2")
	private String apellido2;

	@Column(name = "FECHA_NACIMIENTO")
	private Date fechaNacimiento;
	
	@Column(name = "PESO")
	private Float peso;
	
	@Column(name = "ALTURA")
	private Double altura;
	
	@Column(name = "FOTO", columnDefinition = "LONGBLOB")
	@Lob
	private byte[] foto;
	
	@Column(name = "EXPEDIENTE", columnDefinition = "TEXT")
	@Lob
	@Basic( fetch = FetchType.LAZY)
	private char[] expediente;
	
	//RELACIONES	
	@OneToOne(optional = true, fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
	@JoinColumn(name = "OPERADOR", referencedColumnName = "ID", nullable = true)
	@JsonManagedReference
    private Operador operador;
	
	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "CIUDAD", referencedColumnName = "ID", nullable = true)
	@JsonManagedReference
	private Ciudad ciudad;
	
	@OneToMany(mappedBy = "persona", fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)
	@JsonManagedReference
	private List<Direccion> direcciones;
	
	@OneToMany(mappedBy = "persona", fetch = FetchType.LAZY)
	@JsonManagedReference
	private List<Cuenta> cuentas;
	
	@JoinTable(name = "REL_PERSONA_HOBBY", joinColumns = @JoinColumn(name = "PERSONA", nullable = false), inverseJoinColumns = @JoinColumn(name = "HOBBY", nullable = false))
	@ManyToMany(fetch = FetchType.LAZY)
	@JsonManagedReference
	private List<Hobby> hobbies;

	public Persona(String nombre, String apellido1, String apellido2, Date fechaNacimiento, Float peso, Double altura, byte[] foto) {
		super();
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.fechaNacimiento = fechaNacimiento;
		this.peso = peso;
		this.altura = altura;
		this.foto = foto;
	}
	
	public Persona() {}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido1() {
		return apellido1;
	}

	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}

	public String getApellido2() {
		return apellido2;
	}

	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
	}

	public Date getFechaNacimiento() {
		return fechaNacimiento;
	}

	public void setFechaNacimiento(Date fechaNacimiento) {
		this.fechaNacimiento = fechaNacimiento;
	}

	public byte[] getFoto() {
		return foto;
	}

	public void setFoto(byte[] foto) {
		this.foto = foto;
	}

	public Float getPeso() {
		return peso;
	}

	public void setPeso(Float peso) {
		this.peso = peso;
	}

	public Double getAltura() {
		return altura;
	}

	public void setAltura(Double altura) {
		this.altura = altura;
	}

	public char[] getExpediente() {
		return expediente;
	}

	public void setExpediente(char[] expediente) {
		this.expediente = expediente;
	}

	public Operador getOperador() {
		return operador;
	}

	public void setOperador(Operador operador) {
		this.operador = operador;
	}

	public Ciudad getCiudad() {
		return ciudad;
	}

	public void setCiudad(Ciudad ciudad) {
		this.ciudad = ciudad;
	}

	public List<Direccion> getDirecciones() {
		return direcciones;
	}

	public void setDirecciones(List<Direccion> direcciones) {
		this.direcciones = direcciones;
	}

	public List<Hobby> getHobbies() {
		return hobbies;
	}

	public void setHobbies(List<Hobby> hobbies) {
		this.hobbies = hobbies;
	}

	public List<Cuenta> getCuentas() {
		return cuentas;
	}

	public void setCuentas(List<Cuenta> cuentas) {
		this.cuentas = cuentas;
	}

}
