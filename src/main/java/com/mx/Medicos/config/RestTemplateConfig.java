package com.mx.Medicos.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration // Su funcion cambia aqui, de esta anotacion
public class RestTemplateConfig {
	
	@Bean // Poner la definicion
    RestTemplate restTemplate() {
    	return new RestTemplate();
    }
}
