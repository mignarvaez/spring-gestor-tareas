package com.miguel.spring_gestor_tareas.dto;

import lombok.Builder;

import java.time.LocalDateTime;

/**
 * Record que encapsula informacion de la tarea que se quiere mostrar al usuario
 * - @Builder: Genera automaticamente el patrón Builder para la entidad
 */
@Builder
public record TareaResponse (
        Long id,
        String titulo,
        String descripcion,
        boolean completada,
        LocalDateTime fechaCreacion,
        CategoriaResponse categoriaResponse
){
}
