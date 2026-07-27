package com.miguel.spring_gestor_tareas.repository;

import com.miguel.spring_gestor_tareas.entity.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Interfaz que representa el repositorio que interactua con las entidades
 * - @Repository: marca la clase como un componente de acceso a Datos (DAO),
 * Es decir se encarga de la persistencia y consultas a la DB
 * El nombre por convención es NombreEntidadRepository
 * - Se usa JpaRepository, extendiendola. JpaRepository incluye
 * metodos comunes para trabajar con entidades en una base de datos.
 * La implementación por defecto de JpaRepository que Spring usa es SimpleJpaRepository,
 * y se crea automáticamente mediante proxies dinámicos al iniciar la aplicación.
 * Se extiende indicandole cuál es la entidad que manejara el repositorio
 * (Tarea) y el tipo de dato de la clave primaria (@Id) de la entidad
 */
@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {


    /**
     * Query derivada de JPA que filtra las tareas según el valor del atributo completada
     * @param completeda el valor del atributo usado en el query
     * @return la lista de tareas cuyo campo completada coincida con el pasado por parametro
     */
    List<Tarea> findByCompletada(boolean completeda);

    /**
     * Query derivada de JPA que busca las tareas cuyo campo titulo contenga la cadena
     * indicada en el parametro titulo sin importar mayusculas o minusculas
     * @param titulo el titulo o fragmento del titulo de las tareas a buscar
     * @return la lista de tareas cuyo titulo contenga el texto dado
     */
    List<Tarea> findByTituloContainingIgnoreCase(String titulo);

    /**
     * Ejecuta una consulta personalizada que filtra según el valor del campo completada
     * - @Query: define una consulta JPQL personalizada. JPQL es un lenguaje de consultas orientado
     * a objetos definido por especificación JPA, permite consultar, actualizar y eliminar entidades
     * java mapeadas a tablas de bases de datos. Usa una sintaxis similar a SQL, pero trabaja directamente
     * con objetos en lugar de filas y columnas
     * - :completada: Es un parametro nombrado en la consulta
     * - :@Param("completada"): vincula el argumento del metodo con el parametro de consulta
     * @param completada el valor a buscar para el campo completada
     * @return la lista de tareas que cuyo campo completada coincida con el que llega por parametro
     */
    @Query("SELECT t FROM Tarea t WHERE t.completada = :completada")
    List<Tarea> findTareasPorEstado(@Param("completada") boolean completada);
}
