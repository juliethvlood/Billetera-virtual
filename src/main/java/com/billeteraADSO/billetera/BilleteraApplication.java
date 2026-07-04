package com.billeteraADSO.billetera;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * Clase principal de la aplicacion Spring Boot de billetera digital.
 * Inicializa el contexto de Spring y habilita los clientes Feign
 * para la comunicacion con servicios externos.
 */
@SpringBootApplication
@EnableFeignClients
public class BilleteraApplication {

	public static void main(String[] args) {
		SpringApplication.run(BilleteraApplication.class, args);
	}
	// ./mvnw spring-boot:run
	// ejecuta la aplicacion completa, copia y pega en al terminal
}
