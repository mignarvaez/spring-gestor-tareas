package com.miguel.spring_gestor_tareas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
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
 * - @Entity: Le indica a JPA/Hibernate que esta clase es una entidad persistente, es decir se debe mapear
 *      a una tabla en la base de datos. Debe tener un campo marcado con @Id(clave primaria), cada atributo
 *      se convierte en una columna a menos que se lo excluya con @Transient.
 *  - @Table(name = "tareas"): Indica el nombre de la tabla con la que sea mapeara la clase
 *  - @Builder: Genera automaticamente el patrón Builder para la entidad, permitiendo crear objetos de manera
 *  legible y flexible sin escribir constructores largos y multiples setters.
 */
@Entity
@Table(name = "tareas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tarea {

    /**
     * Identificador de la tarea
     * - @Id: indica cual es la clave primaria de la entidad
     * - @GeneratedValue(strategy = GenerationType.IDENTITY): Indica que el campo  ID será autogenerado
     *      por la base de datos usando una columna con autoincremento
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Titulo de la tarea
     * - @Column(nullable = false): indica que la columna asociada a este atributo no puede ser nula
     */
    @Column(nullable = false)
    private String titulo;

    /**
     * Descripción de la tarea
     * - @Column(length = 500): Establece una longitud máxima de 500 caracteres para esta columna
     */
    @Column(length = 500)
    private String descripcion;

    /**
     * Indica si la tarea ha sido completada
     * El valor por defecto sera false
     */
    @Column(nullable = false)
    private Boolean completada = false;

    /**
     * Indica la fecha de cración de la tarea.
     * Se usa LocalDateTime: represeneta una fecha y hora sin zona horaria
     * - @Column(name = "fecha_creacion", nullable = false, updatable = false) indica que el campo se almacenará en la columna
     *      llamada fecha_creacion (jpa lo hace automaticamente pero se deja para entender el concepto),
     *      además de indicar que esta columna no puede ser nula y no puede actualizarse después de insertada
     */
    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Relación muchos-a-uno con la tarea {@link Categoria}.
     *
     * <p>Relación muchos-a-uno con la entidad {@link Categoria}, cargada de forma diferida (LAZY),
     * es decir, la categoría solo se obtiene cuando se accede explícitamente a ella,
     * a diferencia de EAGER que la carga inmediatamente junto con la entidad principal (tarea).</p>
     *
     * <p>La columna en la base de datos que almacena la clave foránea es <b>categoria_id</b>,
     * la cual referencia la tabla de categorías.</p>
     *
     * <p>Ejemplo de uso:
     * <pre>{@code
     * Categoria cat = tarea.getCategoria();
     * }</pre>
     * </p>
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    /**
     * Inicializa la fecha de creación de la tarea
     * - @PrePersist: es un callback (metodo que se ejecuta automaticamente durante el ciclo de vida de una entidad)
     *      de JPA que se ejecuta justo antes de insertar la entidad en la base de datos. En este caso antes de
     *      guardar la entidad, se asigna la fecha actual (LocalDateTime.now()) al campo fechaCreacion
     */
    @PrePersist
    protected void onCreate(){
        this.fechaCreacion = LocalDateTime.now();
    }
}
