package com.nelsonpardo.microservices.cuentas_service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Past;

@Entity
public class MovimientoCuenta {
	@Id
	@GeneratedValue
	private Integer idMovimientoCuenta;
	//private Integer idCuenta;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JsonIgnore
	private Cuenta cuenta;
	
	@Past
	private LocalDateTime fecha;
	private String tipoMovimiento;
	private BigDecimal valor;
	private BigDecimal saldo;
	
	/*public MovimientoCuenta(Integer idMovimientoCuenta, Integer idCuenta, LocalDateTime fecha, String tipoMovimiento,
			BigDecimal valor, BigDecimal saldo) {
		super();
		this.idMovimientoCuenta = idMovimientoCuenta;
		//this.idCuenta = idCuenta;
		this.fecha = fecha;
		this.tipoMovimiento = tipoMovimiento;
		this.valor = valor;
		this.saldo = saldo;
	}*/

	public Integer getIdMovimientoCuenta() {
		return idMovimientoCuenta;
	}

	public void setIdMovimientoCuenta(Integer idMovimientoCuenta) {
		this.idMovimientoCuenta = idMovimientoCuenta;
	}

	/*public Integer getIdCuenta() {
		return idCuenta;
	}

	public void setIdCuenta(Integer idCuenta) {
		this.idCuenta = idCuenta;
	}*/

	public LocalDateTime getFecha() {
		return fecha;
	}

	public void setFecha(LocalDateTime fecha) {
		this.fecha = fecha;
	}

	public String getTipoMovimiento() {
		return tipoMovimiento;
	}

	public void setTipoMovimiento(String tipoMovimiento) {
		this.tipoMovimiento = tipoMovimiento;
	}

	public BigDecimal getValor() {
		return valor;
	}

	public void setValor(BigDecimal valor) {
		this.valor = valor;
	}

	public BigDecimal getSaldo() {
		return saldo;
	}

	public void setSaldo(BigDecimal saldo) {
		this.saldo = saldo;
	}

	public Cuenta getCuenta() {
		return cuenta;
	}

	public void setCuenta(Cuenta cuenta) {
		this.cuenta = cuenta;
	}

	@Override
	public String toString() {
		return "MovimientoCuenta [idMovimientoCuenta=" + idMovimientoCuenta + ",  fecha="
				+ fecha + ", tipoMovimiento=" + tipoMovimiento + ", valor=" + valor + ", saldo=" + saldo + "]";
	}
}
