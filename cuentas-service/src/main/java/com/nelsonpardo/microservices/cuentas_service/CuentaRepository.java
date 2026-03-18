package com.nelsonpardo.microservices.cuentas_service;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {
	
}
