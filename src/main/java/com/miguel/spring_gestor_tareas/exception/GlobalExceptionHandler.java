package com.miguel.spring_gestor_tareas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

/**
 * Clase que centraliza el manejo de excepciones en toda la aplicación
 * - @ControllerAdvice convierte una clase en un punto central para manejar
 * excepciones y lógica compartida
 */
@ControllerAdvice
public class GlobalExceptionHandler {


    /**
     * Gestiona las excepciones de tipo TareaNoEncontradaException
     *
     * @param ex      la excepcion TareaNoEncontradaException
     * @param request contiene información de la petición que fallo
     * @return una respuesta de tipo HTTP 404 como un mensaje estructurado con informacion
     * como el mensaje de la excepción, el timestamp y la ruta.
     */
    @ExceptionHandler(TareaNoEncontradaException.class)
    public ResponseEntity<Map<String, Object>> handleTareaNoEncontradaException
    (TareaNoEncontradaException ex, WebRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("message", ex.getMessage());
        // Se omite la informacion del cliente y se elimina el prefijo "uri=" dejando
        // solo la ruta
        body.put("path", request.getDescription(false).
                replace("uri=", ""));

        return new ResponseEntity<>(body, HttpStatus.NOT_FOUND);
    }

    /**
     * Gestiona las demás excepciones
     *
     * @param ex      la excepción a manejar
     * @param request la petición que ocasiono la excepción
     * @return una respuesta de tipo HTTP 500 con información estructurada
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> handleGlobalException
    (Exception ex, WebRequest request) {
        Map<String, Object> body = new HashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("message", "Un error inesperado ocurrio");
        body.put("details", ex.getMessage());
        body.put("path", request.getDescription(false).
                replace("uri=", ""));

        return new ResponseEntity<>(body, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
