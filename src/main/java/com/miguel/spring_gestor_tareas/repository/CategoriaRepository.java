package com.miguel.spring_gestor_tareas.repository;

import com.miguel.spring_gestor_tareas.entity.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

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
 * (Categoria) y el tipo de dato de la clave primaria (@Id) de la entidad
 */
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
