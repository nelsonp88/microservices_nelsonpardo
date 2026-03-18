package com.nelsonpardo.microservices.api_gateway;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApiGatewayConfiguration {
	
	@Bean
	public RouteLocator gatewayRouter(RouteLocatorBuilder builder) {
		return builder.routes()
				.route(p -> p.path("/get")
						.filters(f -> f
								.addRequestHeader("MyHeader", "MyURI")
								.addRequestParameter("MyParam", "MyValue"))
						.uri("http://httpbin.org:80"))
				.route(p -> p.path("/cuentas/**")
						.uri("lb://cuentas"))
				.route(p -> p.path("/clientes/**")
						.uri("lb://clientes"))
				.route(p -> p.path("/clientes-feign/**")
						.uri("lb://clientes"))
				.route(p -> p.path("/clientes-new/**")
						.filters(f -> f.rewritePath("/clientes-new/(?<segment>.*)", "/clientes-feign/${segment}"))
						.uri("lb://clientes"))
				.build();
	}
	
}
