package com.miguel.spring_gestor_tareas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Record que representa una petición relacionada con las tareas
 * Un record en Java es una clase especial, introducida en Java 14, diseñada para representar datos
 * inmutables de forma concisa. Su funcionalidad principal es simplificar la creación de clases de solo
 * datos (DTOs, value objects)
 * DTO (Data Transfer Object) es un objeto simple usado para transportar datos entre capas de una
 * aplicación sin lógica de negocio. Encapsula información y Facilita la separación de responsabilidades,
 * evitando exponer directamente las entidades y permitiendo validar o transformar datos antes de usarlos.
 */
public record TareaRequest(
        /**
         * El titulo de la tarea, entre 3 y 100 caracteres
         * - @NotBlank: Se valida que el campo no sea nulo ni vacio. Se usa Jakarta Validation (antes
         * Bean validation), que es una especificación de java que define un conjunto de anotaciones para
         * validar datos en clases, atributos y métodos.
         * - @Size(min=3, max=100): Se valida el tamaño del campo
         */
        @NotBlank(message = "El titulo es un campo obligatorio")
        @Size(min = 3, max = 100, message = "El titulo debe estar entre 3 y 100 caracteres")
        String titulo,

        /**
         * La descripción de la tarea, entre 3 y 500 caracteres
         * - @Size(min=3, max = 500, message = "La descripción debe tener entre 3 y 500 caracteres")
         */
        @Size(min = 3, max = 500, message = "La descripción debe estar entre 3 y 500 caracteres")
        String descripcion,

        /**
         * Hace referencia a si la tarea ha sido completada o no
         */
        Boolean completada,

        /**
         * La id de la categoría a la que pertenece la tarea
         */
        Long categoriaId
) {
}
