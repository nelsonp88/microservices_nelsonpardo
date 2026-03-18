package com.nelsonpardo.microservices.clientes_service;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Cliente {
	
	@Id
	private Integer idPersona;
	private String nombre;
	private String genero;
	private Integer edad;
	private String tipoDocumento;
	private Integer numeroDocumento;
	private String direccion;
	private Integer telefono;
	private Integer idCliente;
	private String contrasena;
	private String estado;
	private String environment;
	
	public Cliente() {
		
	}
	
	public Cliente(Integer idPersona, String nombre, String genero, Integer edad, String tipoDocumento,
			Integer numeroDocumento, String direccion, Integer telefono, Integer idCliente, String contrasena, String estado) {
		super();
		this.idPersona = idPersona;
		this.nombre = nombre;
		this.genero = genero;
		this.edad = edad;
		this.tipoDocumento = tipoDocumento;
		this.numeroDocumento = numeroDocumento;
		this.direccion = direccion;
		this.telefono = telefono;
		this.idCliente = idCliente;
		this.contrasena = contrasena;
		this.estado = estado;
	}
	
	public Integer getIdPersona() {
		return idPersona;
	}

	public void setIdPersona(Integer idPersona) {
		this.idPersona = idPersona;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public Integer getEdad() {
		return edad;
	}

	public void setEdad(Integer edad) {
		this.edad = edad;
	}

	public String getTipoDocumento() {
		return tipoDocumento;
	}

	public void setTipoDocumento(String tipoDocumento) {
		this.tipoDocumento = tipoDocumento;
	}

	public Integer getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(Integer numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Integer getTelefono() {
		return telefono;
	}

	public void setTelefono(Integer telefono) {
		this.telefono = telefono;
	}

	public Integer getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Integer idCliente) {
		this.idCliente = idCliente;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getEnvironment() {
		return environment;
	}

	public void setEnvironment(String environment) {
		this.environment = environment;
	}

}
