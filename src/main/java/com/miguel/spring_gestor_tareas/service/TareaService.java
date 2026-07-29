package com.miguel.spring_gestor_tareas.service;

import com.miguel.spring_gestor_tareas.dto.TareaRequest;
import com.miguel.spring_gestor_tareas.dto.TareaResponse;
import com.miguel.spring_gestor_tareas.entity.Tarea;
import com.miguel.spring_gestor_tareas.exception.TareaNoEncontradaException;
import com.miguel.spring_gestor_tareas.mapper.TareaMapper;
import com.miguel.spring_gestor_tareas.repository.TareaRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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
     * El mapper de tareas
     */
    private final TareaMapper tareaMapper;

    /**
     * Constructor con inyección de dependencias que inyecta las dependencias necesarias.
     * Si solo hay un solo constructor no hace falta agregar la anotación @Autowired
     *
     * @param tareaRepository el objeto tareaRepository (que spring crea automaticamente)
     * @param tareaMapper el objeto tareaMapper
     */
    public TareaService(TareaRepository tareaRepository, TareaMapper tareaMapper) {
        this.tareaRepository = tareaRepository;
        this.tareaMapper = tareaMapper;
    }

    /**
     * Retorna todas las tareas registradas
     * @return la lista de tareasResponse registradas
     */
    public List<TareaResponse> obtenerTareas() {
        return tareaRepository.findAll().stream()
                .map(tareaMapper::toResponse)
                .toList();
    }

    /**
     * Retorna las tareas paginadas
     * @param pageable el objeto pageable
     * @return las tareas paginadas
     */
    public Page<TareaResponse> obtenerTareas(Pageable pageable) {
        // Con el metodo map de la clase Page se convierte una Tarea a TareaResponse devolviendo un mismo page
        return tareaRepository.findAll(pageable)
                .map(tareaMapper::toResponse);
    }

    /**
     * Busca una tarea por ID
     * @param id la id de la tarea a buscar
     * @return la tareaResponse si la encuentra o la excepción TareaNoEncontradaException
     */
    public TareaResponse obtenerTarea(Long id) {
        Tarea tareaRecuperada = tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNoEncontradaException(id));
        return tareaMapper.toResponse(tareaRecuperada);
    }

    /**
     * Crea una tarea
     * @param tareaRequest el request de la tarea a guardar
     * @return la tareaResponse que se le envia al usuario
     */
    public TareaResponse crearTarea(TareaRequest tareaRequest) {
        Tarea tareaPorCrear = tareaMapper.toEntity(tareaRequest);
        Tarea tareaGuardada = tareaRepository.save(tareaPorCrear);
        return tareaMapper.toResponse(tareaGuardada);
    }

    /**
     * Actualiza una tarea
     * @param id la id de la tarea
     * @param tareaRequest la tarea con la información a actualizar
     * @return la tareaResponse actualizada o lanza la excepción TareaNoEncontradaException
     */
    public TareaResponse actualizarTarea(Long id, TareaRequest tareaRequest) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new TareaNoEncontradaException(id));
        tareaMapper.updateEntityFromRequest(tareaRequest, tarea);
        return tareaMapper.toResponse(tareaRepository.save(tarea));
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
     * @return la lista de tareasResponse con el estado deseado
     */
    public List<TareaResponse> obtenerTareasPorEstado(boolean estado){
        return tareaRepository.findByCompletada(estado).stream()
                .map(tareaMapper::toResponse)
                .toList();
    }

    /**
     * Retorna las tareas paginadas según el estado
     * @param estado el estado a filtrar
     * @param pageable el objeto pageable
     * @return las tareas paginadas
     */
    public Page<TareaResponse> obtenerTareasPorEstado(boolean estado, Pageable pageable) {
        return tareaRepository.findByCompletada(estado, pageable)
                .map(tareaMapper::toResponse);
    }

    /**
     * Retorna la lista de tareas que tengan la palabra pasada por parametro
     * independientemente de si esta en mayuscula o minuscula
     * @param titulo el contenido del titulo a buscar
     * @return la lista de tareas que cumplen con el criterio
     */
    public List<TareaResponse> obtenerTareasPorTitulo(String titulo){
        return tareaRepository.findByTituloContainingIgnoreCase(titulo).stream()
                .map(tareaMapper::toResponse)
                .toList();
    }

    /**
     * Retorna la lista paginada de tareas que tengan en el titulo la palabra
     * pasada por parametro independientemente de si esta en mayuscula o minuscula
     * @param titulo El titulo a buscar
     * @param pageable el objeto pageable
     * @return la lista paginada de tareas que tienen el texto pasado por parametro en su titulo
     */
    public Page<TareaResponse> obtenerTareasPorTitulo(String titulo, Pageable pageable) {
        return tareaRepository.findByTituloContainingIgnoreCase(titulo, pageable)
                .map(tareaMapper::toResponse);
    }

    /**
     * Retorna la lista paginada de tareas que tengan en el titulo la palabra pasada por parametro
     * y el estado indicado
     * @param titulo la palabra a buscar en el titulo
     * @param completada el estado buscado
     * @param pageable el objeto pageable
     * @return la lista de tareas paginadas que cumplen los criterios
     */
    public Page<TareaResponse> obtenerTareasPorTituloYEstado(String titulo, Boolean completada, Pageable pageable) {
        return tareaRepository.findByTituloContainingAndCompleteda(titulo, completada, pageable)
                .map(tareaMapper::toResponse);
    }
}
