package com.miguel.spring_gestor_tareas;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Clase de prueba que usa la anotación RestController
 * La anotación RestController marca la clase como un controlador donde cada método retorna
 * un objeto del dominio (en formato JSON o XML) en vez de una vista.
 * Equivale a usar las anotaciones @Controller y @ResponseBody juntas.
 */
@RestController
public class HolaController {
    /**
     * Función que retorna un mensaje sencillo. Usa la anotación @GetMapping la cuál
     * mapea solicitudes HTTP GET hacia un método especifico de un controlador.
     * @return Un mensaje sencillo
     */
    @GetMapping("/hola")
    public String diHola(){
        return "Hola";
    }
}
