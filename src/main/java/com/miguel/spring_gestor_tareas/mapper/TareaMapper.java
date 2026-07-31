package com.miguel.spring_gestor_tareas.mapper;

import com.miguel.spring_gestor_tareas.dto.CategoriaResponse;
import com.miguel.spring_gestor_tareas.dto.TareaRequest;
import com.miguel.spring_gestor_tareas.dto.TareaResponse;
import com.miguel.spring_gestor_tareas.entity.Categoria;
import com.miguel.spring_gestor_tareas.entity.Tarea;
import com.miguel.spring_gestor_tareas.service.CategoriaService;
import org.springframework.stereotype.Component;

/**
 * Mapper de tarea, un mapper es un componente que se encarga de transformar datos de un objeto a otro.*
 * - @Component: se usa para marcar una clase como un bean administrado por el contenedor de Spring.
 */
@Component
public class TareaMapper {

    /**
     * El servicio que gestiona las categorias. Se hace uso de este servicio
     * debido a que al momento de crear/actualizar una tarea puede o no puede venir el Id de la categoria
     * de la tarea, por lo que debe agregarse al momento en el que la tarea se almacene
     */
    private final CategoriaService categoriaService;

    /**
     * Constructor del servicio de tareaMapper
     * @param categoriaService el servicio de categorias
     */
    public TareaMapper(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    /**
     * Convierte el oobjeto tareaRequest en un objeto Tarea
     * @param tareaRequest el objeto tareaRequest
     * @return el objeto tarea
     */
    public Tarea toEntity(TareaRequest tareaRequest) {

        Categoria categoria = null;
        if(tareaRequest != null && tareaRequest.categoriaId() != null)
            categoria = categoriaService.findById(tareaRequest.categoriaId());

        return Tarea.builder()
                .titulo(tareaRequest.titulo())
                .descripcion(tareaRequest.descripcion())
                .completada(tareaRequest.completada() != null && tareaRequest.completada())
                .categoria(categoria)
                .build();
    }

    /**
     * Convierte el objeto tarea en el objeto tareaResponse
     * @param tarea la tarea
     * @return el objeto tareResponse
     */
    public TareaResponse toResponse(Tarea tarea) {

        // Si existe una categoria asociada a la tarea la maepamos al CategoriaResponse
        CategoriaResponse categoriaResponse = null;
        if (tarea != null && tarea.getCategoria() != null){
            categoriaResponse = CategoriaResponse.builder()
                    .categoriaId(tarea.getCategoria().getId())
                    .nombre(tarea.getCategoria().getNombre())
                    .descripcion(tarea.getCategoria().getDescripcion())
                    .build();
        }

        return TareaResponse.builder()
                .id(tarea.getId())
                .titulo(tarea.getTitulo())
                .descripcion(tarea.getDescripcion())
                .completada(tarea.getCompletada())
                .fechaCreacion(tarea.getFechaCreacion())
                .categoriaResponse(categoriaResponse)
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

        // Si el categoriId existe actualizamos la categoria de la tarea
        if (tareaRequest.categoriaId() != null){
            tarea.setCategoria(categoriaService.findById(tareaRequest.categoriaId()));
        }
    }
}
