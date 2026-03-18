package com.nelsonpardo.microservices.cuentas_service;

import java.math.BigDecimal;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Cuenta {
	
	protected Cuenta() {
		
	}
	
	@Id
	@GeneratedValue
	private Integer idCuenta;
	private Integer numero;
	private String tipo;
	private BigDecimal saldoInicial;
	private BigDecimal saldoDisponible;
	private String estado;
	private Integer idCliente;
	//private String environment;
	
	@OneToMany(mappedBy = "cuenta")
	@JsonIgnore
	private List<MovimientoCuenta> movimientos;
	
	public Cuenta(Integer idCuenta, Integer numero, String tipo, BigDecimal saldoInicial, BigDecimal saldoDisponible, String estado, Integer idCliente) {
		super();
		this.idCuenta = idCuenta;
		this.numero = numero;
		this.tipo = tipo;
		this.saldoInicial = saldoInicial;
		this.setSaldoDisponible(saldoDisponible);
		this.estado = estado;
		this.idCliente = idCliente;
		//this.environment = environment;
	}

	public Integer getIdCuenta() {
		return idCuenta;
	}

	public void setIdCuenta(Integer idCuenta) {
		this.idCuenta = idCuenta;
	}

	public Integer getNumero() {
		return numero;
	}

	public void setNumero(Integer numero) {
		this.numero = numero;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public BigDecimal getSaldoInicial() {
		return saldoInicial;
	}

	public void setSaldoInicial(BigDecimal saldoInicial) {
		this.saldoInicial = saldoInicial;
	}

	public BigDecimal getSaldoDisponible() {
		return saldoDisponible;
	}

	public void setSaldoDisponible(BigDecimal saldoDisponible) {
		this.saldoDisponible = saldoDisponible;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}
	
	public Integer getIdCliente() {
		return idCliente;
	}

	public void setCliente(Integer Cliente) {
		this.idCuenta = Cliente;
	}
	
	/*public String getEnvironment() {
		return environment;
	}

	public void setEnvironment(String environment) {
		this.environment = environment;
	}*/

	public List<MovimientoCuenta> getMovimientos() {
		return movimientos;
	}

	public void setMovimientos(List<MovimientoCuenta> movimientos) {
		this.movimientos = movimientos;
	}

	@Override
	public String toString() {
		return "Cuenta [idCuenta=" + idCuenta + ", numero=" + numero + ", tipo=" + tipo + ", saldoInicial="
				+ saldoInicial + ", estado=" + estado + ", idCliente= " + idCliente + "]";
	}
}
