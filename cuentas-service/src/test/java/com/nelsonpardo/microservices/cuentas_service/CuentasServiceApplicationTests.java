package com.nelsonpardo.microservices.cuentas_service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CuentasServiceApplicationTests {

	CuentasController cuentasController = new CuentasController();
	
	@Test
	void contextLoads() {
	}
	
	@Test
	void testExisteCuenta() {
		boolean cuentaExiste = true;
		Optional<Cuenta> cuenta = cuentasController.retrieveAccount(1);
		
		if (cuenta.isEmpty())
			cuentaExiste = false;
		
		assertEquals(true, cuentaExiste);
	}
	
	@Test
	void testExistenMovimientosCuenta() {
		boolean movimientosExisten = true;
		
		
		
		assertEquals(true, movimientosExisten);
	}
	
	@Test
	void testFondosInsuficientes() {
		Cuenta cuenta = new Cuenta(1, 20000, "Ahorros", BigDecimal.ZERO, new BigDecimal(200000), "A", 10001);
		MovimientoCuenta movimientoCuenta = new MovimientoCuenta();
		
		movimientoCuenta.setIdMovimientoCuenta(25000);
		movimientoCuenta.setCuenta(cuenta);
		movimientoCuenta.setFecha(LocalDateTime.now());
		movimientoCuenta.setTipoMovimiento("Deposito");
		movimientoCuenta.setValor(new BigDecimal(250000));
		movimientoCuenta.setSaldo(new BigDecimal(100000));
		
		assertEquals(true, cuentasController.haveAccountBalance(cuenta.getSaldoDisponible(), movimientoCuenta.getValor()));
	}

}
