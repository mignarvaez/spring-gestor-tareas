package com.miguel.spring_gestor_tareas.controller;

import com.miguel.spring_gestor_tareas.dto.TareaRequest;
import com.miguel.spring_gestor_tareas.dto.TareaResponse;
import com.miguel.spring_gestor_tareas.service.TareaService;
import jakarta.validation.Valid;
import org.jspecify.annotations.NonNull;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Controlador de tareas, se encarga de gestionar peticiones HTTP, validar datos
 * y retornar respuestas
 * - @RestController: marca la clase como un controlador donde cada metodo retorna
 * un objeto del dominio (en formato JSON o XML) en vez de una vista.
 * Equivale a usar las anotaciones @Controller y @ResponseBody juntas.
 * - @RequestMapping: conecta peticiones web con métodos o clase de un controlador. Permite definir la ruta URL,
 * el metodo HTTP y filtrar por parametros/cabeceras. A nivel de clase define una ruta base compartida para
 * agrupar todas las URLs del controlador.
 * - Las rutas pueden retornar los siguientes códigos HTTP:
 * - 200 OK - GET, PUT, DELETE exitoso
 * - 201 CREATED - POST exitoso ()
 * - 404 NOT FOUND - El recurso no existe
 * - 400 Bad request - Datos invalidos
 */
@RestController
@RequestMapping("api/v1/tareas") // localhost:8080/api/v1/tareas
public class TareaController {

    /**
     * El servicio que permite intereactuar con las tareas
     * Se declara como final para que solo pueda ser asignado una vez
     * Este bean es creado y manejado automaticamente por spring, además es un singleton:
     * solo existe una sola instancia de este bean
     */
    private final TareaService tareaService;

    /**
     * Constructor con inyección de dependencias que inyecta las dependencias necesarias.
     * Si solo hay un solo constructor no hace falta agregar la anotación @Autowired
     *
     * @param tareaService el objeto tareaService (que spring crea automaticamente)
     */
    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    /**
     * Retorna todas las tareas registradas
     * - @GetMapping: Sirve para conectar una petición web HTTP GET con un metodo
     * de un controlador, equivale a @RequestMapping(method = RequestMethod.GET)
     *
     * @return una lista con todas las tareas registradas
     */
    @GetMapping
    public List<TareaResponse> listarTareas() {
        return tareaService.obtenerTareas();
    }

    /**
     * Lista las tareas con soporte de paginación y ordenamiento.
     *
     * @param page    número de página a consultar (por defecto 0).
     * @param size    cantidad de elementos por página (por defecto 5).
     * @param sortBy  campo por el cual se ordenan los resultados (por defecto "fechaCreacion").
     * @param sortDir dirección del ordenamiento: ASC o DESC (por defecto DESC).
     * @return ResponseEntity con un mapa que contiene:
     * - "tareas": lista de tareas en la página solicitada.
     * - "totalItems": número total de elementos.
     * - "paginaActual" la página actual
     * - "totalPages": número total de páginas.
     * - "hasNext": indicador si existe una página siguiente.
     * - "hasPrevious": indicador si existe una página anterior.
     * La respuesta se devuelve con estado HTTP 200 (OK).
     */

    @GetMapping("/paginadas")
    public ResponseEntity<Map<String, Object>> listarTareas(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "fechaCreacion") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDir
    ) {
        // Sort es en Spring Data JPA una configuracion de ordenamiento
        Sort sort = sortDir.equalsIgnoreCase("ASC") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<TareaResponse> tareaResponsePage = tareaService.obtenerTareas(pageable);

        return getMapResponseEntity(tareaResponsePage);
    }

    /**
     * Busca una tarea por ID
     * - @GetMapping: Indica que la función solo acepta peticiones GET. Y usa una
     * ruta dinámica (/{id}), el valor entre llaves actua como variable en la dirección
     * web. (tareas/2)
     * - @PathVariable: Extrae valores variables de la ruta de una URL (/{id})
     *
     * @param id La id de la tarea
     * @return Una respuesta con la tarea encontrada o lanza la excepcion
     * TareaNoEncontradaException
     */
    @GetMapping("/{id}")
    public TareaResponse obtenerTareaPorId(@PathVariable Long id) {
        return tareaService.obtenerTarea(id);
    }

    /**
     * Crea una tarea
     * - @PostMapping:Mapea solicitudes HTTP POST, envia datos al servidor y crea nuevos recursos.
     * - @RequestBody: Convierte automáticamene datos del cuerpo de una petición HTTP (como
     * JSON o XML) en un objeto.
     * - ResponseEntity<TareaResponse>: Permite construir una respuesta HTTP completa (Código de estado,
     * headers, etc.) envolviendo al objeto de tipo TareaResponse
     * - @Valid: Activa la validación automática de los objetos que llevan anotaciones de validación
     *
     * @return Una respuesta con código HTTP 201 (created) y la tarea creaada como parte del cuerpo
     */
    @PostMapping
    public ResponseEntity<TareaResponse> crearTarea(@Valid @RequestBody TareaRequest tarea) {
        TareaResponse tareaGuardada = tareaService.crearTarea(tarea);
        return ResponseEntity.status(HttpStatus.CREATED).body(tareaGuardada);
    }

    /**
     * Actualiza una tarea. Podría haberse utilizado PATCH en vez de PUT, pero teniendo en cuenta
     * que son pocos los campos de la entidad a actualizar se usa PUT. PUT actualiza todos los campos
     * del registro con nuevos valores, mientras que PATCH se usa para actualizar algunos campos.
     * - @PutMapping: Mapea solicitudes HTTP hacia un método de un controlador
     * para actualizar o reempalzar un recurso existente. La parte {id} funciona como un parámetro
     * dinámico en URL para saber exactamente que registro modificar.
     * - @PathVariable: Extrae valores variables de la ruta de una URL (/{id})
     * - @RequestBody: Convierte automáticamene datos del cuerpo de una petición HTTP (como
     * JSON o XML) en un objeto.
     * -  ResponseEntity<TareaResponse>: Permite construir una respuesta HTTP completa (Código de estado,
     * headers, etc.) envolviendo al objeto de tipo TareaReponse
     * - @Valid: Activa la validación automática de los objetos que llevan anotaciones de validación
     *
     * @param id           la id de la tarea a actualizar
     * @param tareaRequest una tarea con los campos a actualizar
     * @return Una respuesta con la tareaResponse actualizada
     * 404.
     *
     */
    @PutMapping("/{id}")
    public TareaResponse actualizarTarea(@PathVariable Long id, @Valid @RequestBody TareaRequest tareaRequest) {
        return tareaService.actualizarTarea(id, tareaRequest);
    }

    /**
     * Borra una tarea
     * - @DeleteMapping sirve para mapear solicitudes HTTP DELETE con un método del controlador
     * La parte {id} funciona como un parámetro dinámico en URL para saber exactamente
     * que registro eliminar.
     * - @PathVariable: Extrae valores variables de la ruta de una URL (/{id})
     * - ResponseEntity<Void>: Sirve para enviar una respuesta sin datos, solo con código de estado
     * y cabeceras.
     *
     * @param id la id de la tarea a eliminar
     * @return Devuelve una respuesta HTTP con código 200 si la eliminación fue exitosa o la
     * excepción TareaNotFoundException
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTarea(@PathVariable Long id) {
        tareaService.eliminarTarea(id);
        return ResponseEntity.ok().build();
    }

    /**
     * Retorna las tareas que tengan el estado que llega por parametro
     *
     * @param status el estado a buscar
     * @return la lista de tareas que cumplan con el estado indicado
     */
    @GetMapping("/completada/{status}")
    public List<TareaResponse> obtenerTareasPorEstado(@PathVariable boolean status) {
        return tareaService.obtenerTareasPorEstado(status);
    }

    /**
     * Retorna las tareas que contengan en su titulo el valor indicado por parametro
     * - @RequestParam String titulo: @RequestParam vincula un valor de la query string (?clave=valor)
     * con un argumento del método del controlador.
     * Ejemplo:GET /busqueda?titulo=Reporte
     *
     * @param titulo el valor del titulo a buscar
     * @return la lista de tareas que tengan en su titulo el valor del parametro.
     */
    @GetMapping("/busqueda/titulo")
    public List<TareaResponse> obtenerTareasPorTitulo(@RequestParam String titulo) {
        return tareaService.obtenerTareasPorTitulo(titulo);
    }

    /**
     * Busca tareas aplicando filtros opcionales y paginación.
     *
     * @param titulo     filtro opcional por título de la tarea (puede ser null).
     * @param completada filtro opcional por estado de la tarea (true = completada, false = pendiente).
     * @param page       número de página a consultar (por defecto 0).
     * @param size       cantidad de elementos por página (por defecto 5).
     * @param sortBy     campo por el cual se ordenan los resultados (por defecto "fechaCreacion").
     * @param sortDir    dirección del ordenamiento: ASC o DESC (por defecto DESC).
     * @return ResponseEntity con un mapa que contiene:
     * - "tareas": lista de tareas filtradas en la página solicitada.
     * - "paginaActual": número de la página actual.
     * - "totalItems": número total de elementos encontrados.
     * - "totalPages": número total de páginas disponibles.
     * - "hasNext": indicador si existe una página siguiente.
     * - "hasPrevious": indicador si existe una página anterior.
     * La respuesta se devuelve con estado HTTP 200 (OK).
     * <p>
     * Este endpoint permite combinar filtros por título y estado, o realizar búsquedas generales
     * con soporte de paginación y ordenamiento.
     */

    @GetMapping("/busqueda/filtro")
    public ResponseEntity<Map<String, Object>> buscarTareas(
            @RequestParam(required = false) String titulo,
            @RequestParam(required = false) Boolean completada,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "fechaCreacion") String sortBy,
            @RequestParam(defaultValue = "DESC") String sortDir
    ) {

        // Sort es en Spring Data JPA una configuracion de ordenamiento
        Sort sort = sortDir.equalsIgnoreCase("ASC") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<TareaResponse> tareaResponsePage;

        if (titulo != null && completada != null) {
            // Filtramos por ambos campos
            tareaResponsePage = tareaService.obtenerTareasPorTituloYEstado(titulo,
                    completada, pageable);
        } else if (titulo != null) {
            tareaResponsePage = tareaService.obtenerTareasPorTitulo(titulo, pageable);
        } else if (completada != null) {
            tareaResponsePage = tareaService.obtenerTareasPorEstado(completada, pageable);
        } else {
            tareaResponsePage = tareaService.obtenerTareas(pageable);
        }

        return getMapResponseEntity(tareaResponsePage);
    }

    /**
     * Construye el objeto ResponseEntity con base en la lista paginada de tareas
     *
     * @param tareaResponsePage la lista paginada de tareas
     * @return el objeto ResponseEntity que se envía al cliente
     */
    @NonNull
    private ResponseEntity<Map<String, Object>> getMapResponseEntity(Page<TareaResponse> tareaResponsePage) {
        Map<String, Object> response = new HashMap<>();
        response.put("tareas", tareaResponsePage.getContent());
        response.put("paginaActual", tareaResponsePage.getNumber());
        response.put("totalItems", tareaResponsePage.getTotalElements());
        response.put("totalPages", tareaResponsePage.getTotalPages());
        response.put("hasNext", tareaResponsePage.hasNext());
        response.put("hasPrevious", tareaResponsePage.hasPrevious());

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
