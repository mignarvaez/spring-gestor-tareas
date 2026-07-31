package com.miguel.spring_gestor_tareas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidad que representa una categoria de tarea. Se usan anotaciones de la libreria lombok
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
 *  - @Table(name = "categoria"): Indica el nombre de la tabla con la que sea mapeara la clase
 */
@Entity
@Table(name = "categorias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Categoria {
    /**
     * El id de la categoria
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * El nombre de la categoria, el cual debe no puede ser nulo y debe ser único
     */
    @Column(nullable = false, unique = true)
    private String nombre;

    /**
     * La descripción de la categoria.
     */
    @Column(length = 300)
    private String descripcion;
}
