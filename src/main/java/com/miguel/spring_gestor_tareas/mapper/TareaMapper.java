package com.miguel.spring_gestor_tareas.mapper;

import com.miguel.spring_gestor_tareas.dto.TareaRequest;
import com.miguel.spring_gestor_tareas.dto.TareaResponse;
import com.miguel.spring_gestor_tareas.entity.Tarea;
import org.springframework.stereotype.Component;

/**
 * Mapper de tarea, un mapper es un componente que se encarga de transformar datos de un objeto a otro.*
 * - @Component: se usa para marcar una clase como un bean administrado por el contenedor de Spring.
 */
@Component
public class TareaMapper {
    /**
     * Convierte el oobjeto tareaRequest en un objeto Tarea
     * @param tareaRequest el objeto tareaRequest
     * @return el objeto tarea
     */
    public Tarea toEntity(TareaRequest tareaRequest) {
        return Tarea.builder()
                .titulo(tareaRequest.titulo())
                .descripcion(tareaRequest.descripcion())
                .completada(tareaRequest.completada() != null && tareaRequest.completada())
                .build();
    }

    /**
     * Convierte el objeto tarea en el objeto tareaResponse
     * @param tarea la tarea
     * @return el objeto tareResponse
     */
    public TareaResponse toResponse(Tarea tarea) {
        return TareaResponse.builder()
                .id(tarea.getId())
                .titulo(tarea.getTitulo())
                .descripcion(tarea.getDescripcion())
                .completada(tarea.getCompletada())
                .fechaCreacion(tarea.getFechaCreacion())
                .build();
    }

    /**
     * Actualiza una tarea con la información de tareaRequest
     * @param tareaRequest el objeto con la información actualizada
     * @param tarea la tarea a actualizar
     */
    public void updateEntityFromRequest(TareaRequest tareaRequest, Tarea tarea) {
        tarea.setTitulo(tareaRequest.titulo());
        tarea.setDescripcion(tareaRequest.descripcion());
        tarea.setCompletada(tareaRequest.completada());
    }
}
