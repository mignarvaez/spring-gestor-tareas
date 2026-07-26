package com.miguel.spring_gestor_tareas.controller;

import com.miguel.spring_gestor_tareas.entity.Tarea;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Controlador de tareas
 * - @RestController: marca la clase como un controlador donde cada método retorna
 *      un objeto del dominio (en formato JSON o XML) en vez de una vista.
 *      Equivale a usar las anotaciones @Controller y @ResponseBody juntas.
 * - @RequestMapping: conecta peticiones web con métodos o clase de un controlador. Permite definir la ruta URL
 *      el método HTTP y filtrar por parametros/cabeceras. A nivel de clase define una ruta base compartida para
 *      agrupar todas las URLs del controlador.
 * - Las rutas pueden retornar los siguientes códigos HTTP:
 *      - 200 OK - GET, PUT, DELETE exitoso
 *      - 201 CREATED - POST exitoso ()
 *      - 404 NOT FOUND - El recurso no existe
 *      - 400 Bad request - Datos invalidos
 */
@RestController
@RequestMapping("api/v1/tareas") // localhost:8080/api/v1/tareas
public class TareaController {

    // Lista de tareas que temporalmente se almacenan en memoria
    private List<Tarea> tareas = new ArrayList<>();
    private Long nextId = 1L;

    /**
     * Retorna todas las tareas registradas
     * - @GetMapping: Sirve para conectar una petición web HTTP GET con un metodo
     *      de un controlador, equivale a @RequestMapping(method = RequestMethod.GET)
     * @return una lista con todas las tareas registradas
     */
    @GetMapping
    public List<Tarea> listarTareas(){
        return tareas;
    }

    /**
     * Busca una tarea por ID
     * - @GetMapping: Indica que la función solo acepta peticiones GET. Y usa una
     *      ruta dinámica (/{id}),el valor entre llaves actua como variable en la dirección
     *      web. (tareas/2)
     * - @PathVariable: Extrae valores variables de la ruta de una URL (/{id})
     * @param id La id de la tarea
     * @return La tarea cuya id coincide con la indicada.
     */
    @GetMapping("/{id}")
    public Tarea obtenerTareaPorId(@PathVariable Long id){
        return tareas.stream()
                .filter(tarea -> tarea.getId().equals(id))
                .findFirst()
                .orElse(null );
    }

    /**
     * Crea una tarea
     * - @PostMapping:Mapea solicitudes HTTP POST, envia datos al servidor y crea nuevos recursos.
     * - @RequestBody: Convierte automáticamene datos del cuerpo de una petición HTTP (como
     *      JSON o XML) en un objeto.
     * @return la tarea creada
     */
    @PostMapping
    public Tarea crearTarea(@RequestBody Tarea tarea){
        tarea.setId(nextId++);
        tarea.setFechaCreacion(LocalDateTime.now());
        tarea.setCompletada(true);
        tareas.add(tarea);
        return tarea;
    }

    /**
     * Actualiza una tarea. Podría haberse utilizado PATCH en vez de PUT, pero teniendo en cuenta
     * que son pocos los campos de la entidad a actualizar se usa PUT. PUT actualiza todos los campos
     * del registro con nuevos valores, mientras que PATCH se usa para actualizar algunos campos.
     * - @PutMapping: Mapea solicitudes HTTP hacia un método de un controlador
     *      para actualizar o reempalzar un recurso existente. La parte {id} funciona como un parámetro
     *      dinámico en URL para saber exactamente que registro modificar.
     * - @PathVariable: Extrae valores variables de la ruta de una URL (/{id})
     * - @RequestBody: Convierte automáticamene datos del cuerpo de una petición HTTP (como
     *      *      JSON o XML) en un objeto.
     * @param id la id de la tarea a actualizar
     * @param tareaActualizada una tarea con los campos a actualizar
     * @return la tarea actualizada
     */
    @PutMapping("/{id}")
    public Tarea actualizarTarea(@PathVariable Long id, @RequestBody Tarea tareaActualizada)
    {
        for (int i = 0; i < tareas.size(); i++) {
            Tarea tarea = tareas.get(i);
            if (tarea.getId().equals(id)){
                // En la tarea actualizada colocamos el id de la tarea antigua
                // y la fecha de creación
                // luego ponemos la tarea actualizada en el lugar de la tarea antigua
                tareaActualizada.setId(id);
                tareaActualizada.setFechaCreacion(tarea.getFechaCreacion());
                tareas.set(i, tareaActualizada);
                return tareaActualizada;
            }
        }
        return null;
    }

    /**
     * Borra una tarea
     * - @DeleteMapping sirve para mapear solicitudes HTTP DELETE con un método del controlador
     *      La parte {id} funciona como un parámetro dinámico en URL para saber exactamente
     *      que registro eliminar.
     * - @PathVariable: Extrae valores variables de la ruta de una URL (/{id})
     * @param id la id de la tarea a eliminar
     */
    @DeleteMapping("/{id}")
    public void eliminarTarea(@PathVariable Long id){
        tareas.removeIf(tarea -> tarea.getId().equals(id));
    }
}
