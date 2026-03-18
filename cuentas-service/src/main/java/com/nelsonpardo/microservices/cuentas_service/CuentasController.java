package com.nelsonpardo.microservices.cuentas_service;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.math.BigDecimal;
import java.net.URI;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
//import org.springframework.web.client.RestTemplate;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

@RestController
public class CuentasController {
	
	//@Autowired
	//private ClientesProxy proxy;
	
	private Logger logger = LoggerFactory.getLogger(CuentasController.class);
	
	@Autowired
	private CuentaRepository cuentaRepository;
	
	@Autowired
	private MovimientoCuentaRepository movimientoCuentaRepository;
	
	@GetMapping("/cuentas")
	public List<Cuenta> retrieveAllAccounts() {
		
		logger.info("retrieveAllAccounts called");
		return cuentaRepository.findAll();
	}

	@GetMapping("/cuentas/{id}")
	public Optional<Cuenta> retrieveAccount(@PathVariable long id) {
		Optional<Cuenta> cuenta = cuentaRepository.findById(id);
		
		logger.info("retrieveAccount called with ID {}", id);
		
		if (cuenta == null)
			throw new RuntimeException("No se encontraron datos para la cuenta con ID " + id);
		
		return cuenta;
	}
	
	/*@GetMapping("/cuentas/cliente/{id}")
	public List<Cuenta> retrieveCuentasByCliente(@PathVariable long id) {
		
		ResponseEntity<Cuenta> responseEntity = new RestTemplate().getForEntity("http://localhost:8000/clientes/{id}", Cuenta.class, id);		
		Cuenta cuentaCliente = responseEntity.getBody();
		int idCliente = cuentaCliente.getIdCliente();

		List<Cuenta> cuentas = cuentaRepository.findAll().stream().filter(account -> account.getIdCliente() == idCliente).toList();
		return cuentas;
	}
	
	@GetMapping("/cuentas-feign/cliente/{id}")
	public List<Cuenta> retrieveCuentasByClienteFeign(@PathVariable long id) {
		Cuenta cuenta = proxy.retrieveCliente(id);
		int idCliente = cuenta.getIdCliente();
		List<Cuenta> cuentas = cuentaRepository.findAll().stream().filter(account -> account.getIdCliente() == idCliente).toList();
		return cuentas;
	}*/
	
	
	
	@DeleteMapping("/cuentas/{id}")
	public void deleteCuenta(@PathVariable long id) {
		cuentaRepository.deleteById(id);
	}
	
	@PostMapping("/cuentas")
	public ResponseEntity<Cuenta> createCuenta(@Valid @RequestBody Cuenta cuenta) {
		
		Cuenta savedCuenta = cuentaRepository.save(cuenta);
		
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(savedCuenta.getIdCuenta())
				.toUri();
		
		return ResponseEntity.created(location ).build();
	}
	
	@PutMapping("/cuentas/{id}")
	public ResponseEntity<Cuenta> updateCuenta(@PathVariable int id, @RequestBody Cuenta cuenta){
		
		cuentaRepository.save(cuenta);
		return new ResponseEntity<Cuenta>(cuenta, HttpStatus.OK);
	}
	
	@GetMapping("/cuentas/{id}/movimientos")
	public List<MovimientoCuenta> retrieveMovementsForAccount(@PathVariable long id) {
		Optional<Cuenta> cuenta = cuentaRepository.findById(id);
		
		if (cuenta == null)
			throw new RuntimeException("No se encontraron datos para la cuenta con ID " + id);
		
		return cuenta.get().getMovimientos();
	}
	
	@GetMapping("/cuentas/{id}/movimientos/desde/{dateFrom}/hasta/{dateTo}")
	public List<MovimientoCuenta> retrieveMovementsForAccountDate(@PathVariable long id, @PathVariable String dateFrom, @PathVariable String dateTo) {
		Optional<Cuenta> cuenta = cuentaRepository.findById(id);
		
		if (cuenta == null)
			throw new RuntimeException("No se encontraron datos para la cuenta con ID " + id);
		
		//return cuenta.get().getMovimientos();
		
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		LocalDate fechaDesde = LocalDate.parse(dateFrom, formatter);
		LocalDate fechaHasta = LocalDate.parse(dateTo, formatter);
        
		return movimientoCuentaRepository.findAll()
				.stream()
				.filter(obj -> obj.getFecha().toLocalDate().isAfter(fechaDesde))
				.filter(obj -> obj.getFecha().toLocalDate().isBefore(fechaHasta))
				.toList();
	}
	
	@GetMapping("/cuentas/{id}/movimientos/{idMovimiento}")
	public EntityModel<MovimientoCuenta> retrieveAccountMovement(@PathVariable long id, @PathVariable long idMovimiento) {
		Optional<Cuenta> cuenta = cuentaRepository.findById(id);
		
		if (cuenta == null)
			throw new RuntimeException("No se encontraron datos para la cuenta con ID " + id);
		
		Optional<MovimientoCuenta> movimientoCuenta = movimientoCuentaRepository.findById(idMovimiento);
		
		EntityModel<MovimientoCuenta> entityModel = EntityModel.of(movimientoCuenta.get());
		
		WebMvcLinkBuilder link = linkTo(methodOn(this.getClass()).retrieveMovementsForAccount(id));
		entityModel.add(link.withRel("all-movimientos_cuenta"));
		
		return entityModel;
		
	}
	
	@PostMapping("/cuentas/{id}/movimientos")
	public ResponseEntity<Object> createMovementsForAccount(@PathVariable long id, @Valid @RequestBody MovimientoCuenta movimientoCuenta) {
		Optional<Cuenta> cuenta = cuentaRepository.findById(id);
		
		if (cuenta.isEmpty())
			throw new RuntimeException("No se encontraron datos para la cuenta con ID " + id);
		
		movimientoCuenta.setCuenta(cuenta.get());
		
		if (movimientoCuenta.getValor().compareTo(BigDecimal.ZERO) > 0) {
			cuenta.get().setSaldoDisponible(cuenta.get().getSaldoDisponible().add(movimientoCuenta.getValor()));
		} else {
			if (haveAccountBalance(cuenta.get().getSaldoDisponible(), movimientoCuenta.getValor())) {
				cuenta.get().setSaldoDisponible(cuenta.get().getSaldoDisponible().subtract(movimientoCuenta.getValor()));
			} else {
				throw new RuntimeException("Saldo no disponible. Fondos insuficientes");
			}
		}
		
		MovimientoCuenta savedMovimientoCuenta = movimientoCuentaRepository.save(movimientoCuenta);
		
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(savedMovimientoCuenta.getIdMovimientoCuenta())
				.toUri();
		
		return ResponseEntity.created(location).build();
	}
	
	@PutMapping("/clientes/{id}/movimientos/{idMovimiento}")
	public ResponseEntity<MovimientoCuenta> updateMovementsForAccount(@PathVariable long id, @RequestBody MovimientoCuenta movimientoCuenta){
		
		movimientoCuentaRepository.save(movimientoCuenta);
		return new ResponseEntity<MovimientoCuenta>(movimientoCuenta, HttpStatus.OK);
	}
	
	public boolean haveAccountBalance(BigDecimal saldoDisponible, BigDecimal valorMovimiento) {
		return saldoDisponible.compareTo(valorMovimiento) >= 0;
	}

}
