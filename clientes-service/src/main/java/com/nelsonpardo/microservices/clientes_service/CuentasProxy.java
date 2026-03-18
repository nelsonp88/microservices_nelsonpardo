package com.nelsonpardo.microservices.clientes_service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="cuentas")
public interface CuentasProxy {
	
	@GetMapping("/cuentas")
	public List<Cuenta> retrieveAllAccounts();
}
