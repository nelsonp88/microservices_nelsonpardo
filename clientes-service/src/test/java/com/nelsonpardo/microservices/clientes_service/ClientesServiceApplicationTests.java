package com.nelsonpardo.microservices.clientes_service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ClientesServiceApplicationTests {
	
	ClientesController clientesController = new ClientesController();
	
	@Test
	void contextLoads() {
	}
	
	@Test
	void testExisteCliente() {
		boolean clienteExiste = true;
		Optional<Cliente> cliente = clientesController.retrieveClient(10002);
		
		if (cliente.isEmpty())
			clienteExiste = false;
		
		assertEquals(true, clienteExiste);
	}

}
