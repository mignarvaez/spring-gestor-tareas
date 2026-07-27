package com.miguel.spring_gestor_tareas.service;

import com.miguel.spring_gestor_tareas.entity.Tarea;
import com.miguel.spring_gestor_tareas.exception.TareaNoEncontradaException;
import com.miguel.spring_gestor_tareas.repository.TareaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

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
public class TareaService {

    /**
     * El repositorio para intereactuar con la entidad tarea
     * Se declara como final para que solo pueda ser asignado una vez
     * Este bean es creado y manejado automaticamente por spring, además es un singleton:
     * solo existe una sola instancia de este bean
     */
    private final TareaRepository tareaRepository;

    /**
     * Constructor con inyección de dependencias que inyecta las dependencias necesarias.
     * Si solo hay un solo constructor no hace falta agregar la anotación @Autowired
     *
     * @param tareaRepository el objeto tareaRepository (que spring crea automaticamente)
     */
    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    /**
     * Retorna todas las tareas registradas
     * @return la lista de tareas registradas
     */
    public List<Tarea> obtenerTareas() {
        return tareaRepository.findAll();
    }

    /**
     * Busca una tarea por ID
     * @param id la id de la tarea a buscar
     * @return la tarea si la encuentra o la excepción TareaNoEncontradaException
     */
    public Tarea obtenerTarea(Long id) {
        return tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNoEncontradaException(id));
    }

    /**
     * Crea una tarea
     * @param tarea la tarea a guardar
     * @return la tarea creada
     */
    public Tarea crearTarea(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    /**
     * Actualiza una tarea
     * @param id la id de la tarea
     * @param tareaActualizada la tarea con la información a actualizar
     * @return la tarea actualizada o lanza la excepción TareaNoEncontradaException
     */
    public Tarea actualizarTarea(Long id, Tarea tareaActualizada) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNoEncontradaException(id));

        tarea.setTitulo(tareaActualizada.getTitulo());
        tarea.setDescripcion(tareaActualizada.getDescripcion());
        tarea.setCompletada(tareaActualizada.getCompletada());
        return tareaRepository.save(tarea);
    }

    /**
     * Elimina una tarea
     * @param id la id de la tarea a eliminar
     */
    public void eliminarTarea(Long id) {
        Tarea tarea =  tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNoEncontradaException(id));
        tareaRepository.delete(tarea);
    }

    /**
     * Retorna la lista de tareas según el estado indicado
     * @param estado el estado por el que filtrar las tareas
     * @return la lista de tareas con el estado deseado
     */
    public List<Tarea> obtenerTareasPorEstado(boolean estado){
        return tareaRepository.findByCompletada(estado);
    }

    /**
     * Retorna la lista de tareas que tengan la palabra pasada por parametro
     * independientemente de si esta en mayuscula o minuscula
     * @param titulo el contenido del titulo a buscar
     * @return la lista de tareas que cumplen con el criterio
     */
    public List<Tarea> obtenerTareasPorTitulo(String titulo){
        return tareaRepository.findByTituloContainingIgnoreCase(titulo);
    }
}
