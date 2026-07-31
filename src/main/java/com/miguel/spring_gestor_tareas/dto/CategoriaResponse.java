package com.miguel.spring_gestor_tareas.dto;

import lombok.Builder;

/**
 * Record que representa la categoria que se muestra al usuario
 * @param categoriaId la id de la categoria
 * @param nombre el nombre de la categoria
 * @param descripcion la descripción
 * - @Builder: Genera automaticamente el patrón Builder para la entidad
 */
@Builder
public record CategoriaResponse(
        Long categoriaId,
        String nombre,
        String descripcion
) {
}
