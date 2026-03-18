package com.nelsonpardo.microservices.clientes_service;

import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import jakarta.validation.Valid;

@Configuration(proxyBeanMethods = false)
class RestClientConfiguration {

    @Bean
	RestClient restClient(RestClient.Builder builder) {
        return builder.build();
    }
}

@RestController
public class ClientesController {
	
	@Autowired
	private CuentasProxy proxy;
	
	//@Autowired
	//private RestTemplate restTemplate;
	
	@Autowired
    private RestClient restClient;
	
	@Autowired
	private ClienteRepository clienteRepository;
	
	@Autowired
	private Environment environment;
	
	@GetMapping("/clientes")
	public List<Cliente> retrieveAllClients() {
		return clienteRepository.findAll();
	}
	
	@GetMapping("/clientes/{id}")
	public Optional<Cliente> retrieveClient(@PathVariable long id) {
		Optional<Cliente> cliente = clienteRepository.findById(id);
		
		if (cliente == null) {
			throw new RuntimeException("No se encontraron datos para el cliente con ID " + id);
		}
		
		String port = environment.getProperty("local.server.port");
		cliente.get().setEnvironment(port);		
		
		return cliente;
	}
	
	@GetMapping("/clientes/{id}/cuentas")
	public List<Cuenta> retrieveCuentasByCliente(@PathVariable long id) {
			
		/*ResponseEntity<Cuenta[]> responseEntity = restTemplate.getForEntity("http://localhost:8000/cuentas", Cuenta[].class, id);		
		Cuenta[] cuentasAll = responseEntity.getBody();*/
		
		Cuenta[] cuentasAll = restClient.get()
                .uri("http://localhost:8000/cuentas")
                .retrieve()
                .body(Cuenta[].class);
		
		List<Cuenta> cuentas = Arrays.asList(cuentasAll).stream().filter(account -> account.getIdCliente() == id).toList();
		return cuentas;
	}
	
	@GetMapping("/clientes-feign/cliente/{id}")
	public List<Cuenta> retrieveCuentasByClienteFeign(@PathVariable long id) {
		List<Cuenta> cuentasAll = proxy.retrieveAllAccounts();
		List<Cuenta> cuentas = cuentasAll.stream().filter(account -> account.getIdCliente() == id).toList();
		return cuentas;
	}
	
	@DeleteMapping("/clientes/{id}")
	public void deleteCliente(@PathVariable long id) {
		clienteRepository.deleteById(id);
	}
	
	@PostMapping("/clientes")
	public ResponseEntity<Cliente> createCliente(@Valid @RequestBody Cliente cliente) {
		
		Cliente savedCliente = clienteRepository.save(cliente);
		
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(savedCliente.getIdPersona())
				.toUri();
		
		return ResponseEntity.created(location).build();
	}
	
	@PutMapping("/clientes/{id}")
	public ResponseEntity<Cliente> updateCliente(@PathVariable int id, @RequestBody Cliente cliente){
		
		clienteRepository.save(cliente);
		return new ResponseEntity<Cliente>(cliente, HttpStatus.OK);
	}

}
