package com.miguel.spring_gestor_tareas.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entidad que representa una tarea. Se usan anotaciones de la libreria lombok
 * - @Data: Sirve para generar automaticamente getters (@Getter), setters (@Setter)
 *      ToString (@ToString - imprime los valores de las propiedades de la clase),
 *      Equals y HasCode para comparar objetos con base en sus campos (@EqualsAndHashCode) Y
 *      RequiredArgsConstructor: inicializa campos marcados como final o con etiqueta nonNull
 * - @NoArgsConstructor: Crea constructor vacio, usado por frameworks como Hibernate.
 * - @AllArgsConstructor: Genera constructor con un parametro por cada uno de los campos definidos en la clase.
 *      Usado para facilitar inicializacion de objetos.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Tarea {

    /**
     * Identificador de la tarea
     */
    private Long id;

    /**
     * Titulo de la tarea
     */
    private String titulo;

    /**
     * Descripción de la tarea
     */
    private String descripcion;

    /**
     * Indica si la tarea ha sido completada
     * Se usa el objeto Boolean en vez del tipo de dato
     * primitivo debido a que al momento de deserializar
     * el campo desde el request este viene nulo (si no especificamos
     * en el request el valor del campo)
     */
    private Boolean completada;

    /**
     * Indica la fecha de cración de la tarea.
     * Se usa LocalDateTime: represeneta una fecha y hora sin zona horaria
     */
    private LocalDateTime fechaCreacion;
}
