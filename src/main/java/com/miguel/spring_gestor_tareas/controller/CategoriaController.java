package com.miguel.spring_gestor_tareas.controller;

import com.miguel.spring_gestor_tareas.entity.Categoria;
import com.miguel.spring_gestor_tareas.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador de categorías, se encarga de gestionar peticiones HTTP, validar datos
 * y retornar respuestas
 * - @RestController: marca la clase como un controlador donde cada método retorna
 * un objeto del dominio (en formato JSON o XML) en vez de una vista.
 * Equivale a usar las anotaciones @Controller y @ResponseBody juntas.
 * - @RequestMapping: conecta peticiones web con métodos o clase de un controlador. Permite definir la ruta URL,
 * el método HTTP y filtrar por parametros/cabeceras. A nivel de clase define una ruta base compartida para
 * agrupar todas las URLs del controlador.
 */
@RestController
@RequestMapping("api/v1/categorias")
public class CategoriaController {

    /**
     * El servicio que gestiona categorias
     */
    private final CategoriaService categoriaService;

    /**
     * El constructor que inyecta la dependencia categorias
     * @param categoriaService el servicio categoria creado y gestionado por spring
     */
    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    /**
     * Retorna la categoria correspondiente al ID suministrado
     * @param id el ID a buscar
     * @return la categoria buscada
     * - @RequestParam String titulo: @RequestParam vincula un valor de la query string (?clave=valor)
     * con un argumento del metodo del controlador.
     * Ejemplo:GET /busqueda?titulo=Reporte
     */
    @GetMapping
    public Categoria findById(@RequestParam Long id) {
        return categoriaService.findById(id);
    }

    /**
     * Crea una categoria
     * - @PostMapping:Mapea solicitudes HTTP POST, envia datos al servidor y crea nuevos recursos.
     * - @RequestBody: Convierte automáticamene datos del cuerpo de una petición HTTP (como
     * JSON o XML) en un objeto.
     * - ResponseEntity<Categoria>: Permite construir una respuesta HTTP completa (Código de estado,
     * headers, etc.) envolviendo al objeto de tipo Categoria
     * - @Valid: Activa la validación automática de los objetos que llevan anotaciones de validación
     *
     * @return Una respuesta con código HTTP 201 (created) y la categoria creada como parte del cuerpo
     */
    @PostMapping
    public ResponseEntity<Categoria> create(@RequestBody Categoria categoriaPorCrear) {
        Categoria categoria =  categoriaService.create(categoriaPorCrear);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoria);
    }
}
