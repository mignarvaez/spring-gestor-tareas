package com.miguel.spring_gestor_tareas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * La anotación SpringBootApplication define la clase principal, activa la configuración automaticva
 * y busca componentes. Es la combinacion de las anotaciones
 * - @Configuration: Permite registrar beans (objetos java creados, configurados y gestionados por el
 * 		contenedor de inversion (IoC) de spring) adicionales en el contexto de la aplicación usando métodos anotados
 * 		con @Bean
 * - @EnableAutoConfiguration: Configura de forma automatica el proyecto según dependencias existentes en el classpath
 * - @ComponentScan: Busca clases etiquetadas como controladores o servicios dentro del paquete actual y sus subpaquetes
 */
@SpringBootApplication
public class SpringGestorTareasApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringGestorTareasApplication.class, args);
	}

}
