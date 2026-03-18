package com.nelsonpardo.microservices.cuentas_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="clientes")
public interface ClientesProxy {
	
	@GetMapping("/clientes/{id}")
	public Cuenta retrieveCliente(@PathVariable long id);
}
