package com.miguel.spring_gestor_tareas.exception;

/**
 * Clase de excepcion personalizada para indicar que una tarea no fue encontrada
 *
 * Extiende de RuntimeException, es decir es una unchecked exception
 */
public class TareaNoEncontradaException extends RuntimeException {
    /**
     * Constructor que permite tener un mensaje personalizado asociado a la excepción
     * @param id la id de la tarea que no fue encontrada
     */
    public TareaNoEncontradaException(Long id) {
        super("Tarea no encontrada con id: " + id);
    }
}
