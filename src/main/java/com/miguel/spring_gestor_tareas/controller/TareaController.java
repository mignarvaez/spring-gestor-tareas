package com.miguel.spring_gestor_tareas.controller;

import com.miguel.spring_gestor_tareas.entity.Tarea;
import com.miguel.spring_gestor_tareas.service.TareaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controlador de tareas, se encarga de gestionar peticones HTTP, validar datos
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
    public List<Tarea> listarTareas() {
        return tareaService.obtenerTareas();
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
    public Tarea obtenerTareaPorId(@PathVariable Long id) {
        return tareaService.obtenerTarea(id);
    }

    /**
     * Crea una tarea
     * - @PostMapping:Mapea solicitudes HTTP POST, envia datos al servidor y crea nuevos recursos.
     * - @RequestBody: Convierte automáticamene datos del cuerpo de una petición HTTP (como
     * JSON o XML) en un objeto.
     * - ResponseEntity<Tarea>: Permite construir una respuesta HTTP completa (Código de estado,
     * headers, etc.) envolviendo al objeto de tipo Tarea
     *
     * @return Una respuesta con código HTTP 201 (created) y la tarea creaada como parte del cuerpo
     */
    @PostMapping
    public ResponseEntity<Tarea> crearTarea(@RequestBody Tarea tarea) {
        Tarea tareaGuardada = tareaService.crearTarea(tarea);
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
     * -  ResponseEntity<Tarea>: Permite construir una respuesta HTTP completa (Código de estado,
     * headers, etc.) envolviendo al objeto de tipo Tarea
     *
     * @param id               la id de la tarea a actualizar
     * @param tareaActualizada una tarea con los campos a actualizar
     * @return Una respuesta con la entidad actualizada o lanza excepción TareaNotFoundException
     * 404.
     *
     */
    @PutMapping("/{id}")
    public Tarea actualizarTarea(@PathVariable Long id, @RequestBody Tarea tareaActualizada) {
        return tareaService.actualizarTarea(id, tareaActualizada);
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
    @GetMapping("/completeda/{status}")
    public List<Tarea> obtenerTareasPorEstado(@PathVariable boolean status) {
        return tareaService.obtenerTareasPorEstado(status);
    }

    /**
     * Retorna las tareas que contengan en su titulo el valor indicado por parametro
     * - @RequestParam String titulo: @RequestParam vincula un valor de la query string (?clave=valor)
     * con un argumento del método del controlador.
     * Ejemplo:GET /buscar?titulo=Reporte
     * @param titulo el valor del titulo a buscar
     * @return la lista de tareas que tengan en su titulo el valor del parametro.
     */
    @GetMapping("/busqueda")
    public List<Tarea> obtenerTareasPorTitulo(@RequestParam String titulo) {
        return tareaService.obtenerTareasPorTitulo(titulo);
    }
}
