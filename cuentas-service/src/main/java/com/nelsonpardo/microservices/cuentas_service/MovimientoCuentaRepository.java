package com.nelsonpardo.microservices.cuentas_service;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MovimientoCuentaRepository extends JpaRepository<MovimientoCuenta, Long> {
	
}
