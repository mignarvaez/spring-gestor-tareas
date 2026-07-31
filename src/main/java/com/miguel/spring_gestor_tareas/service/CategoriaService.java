package com.miguel.spring_gestor_tareas.service;

import com.miguel.spring_gestor_tareas.entity.Categoria;
import com.miguel.spring_gestor_tareas.repository.CategoriaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

/**
 * Clase servicio encargada de la logica de negocio, la orquestración
 * y las transacciones
 * - @Service: Marca la clase como un componente de servicio
 * - @Transactional: indica que los métodos de la clase deben ejecutarse dentro
 * de una transacción de datos, es decir las operaciones deben ser atomicas
 * si algo falla, se hace rollback.
 */
@Service
@Transactional
public class CategoriaService {

    /**
     * El repositorio que interactúa con la entidad categoria
     */
    private final CategoriaRepository categoriaRepository;

    /**
     * Constructor con inyección de dependencias
     * @param categoriaRepository el repositorio que es inyectado por spring
     */
    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    /**
     * Encuentra la categoría según la id
     * @param id la id de la categoria
     * @return la categoría si la encontró, null en caso contrario
     */
    public Categoria findById(Long id) {
        return categoriaRepository.findById(id).orElse(null);
    }

    /**
     * Crea una categoria
     * @param categoria la categoría a crear
     * @return la categoria creada
     */
    public Categoria create(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
}
