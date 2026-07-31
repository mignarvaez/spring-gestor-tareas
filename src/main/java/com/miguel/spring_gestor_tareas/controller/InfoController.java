package com.miguel.spring_gestor_tareas.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador que muestra cierta información de la aplicación
 */
@RestController
@RequestMapping("/api/v1/info")
public class InfoController {
    /**
     * Inyecta directamente el valor de una propiedad definida en el archivo
     * de configuracion. En este caso la variable es app.name
     */
    @Value("${app.name}")
    private String appName;

    /**
     * Inyecta directamente el valor de una propiedad definida en el archivo
     * de configuracion. En este caso la variable es app.version
     */
    @Value("${app.version}")
    private String appVersion;

    /**
     * Inyecta directamente el valor de una propiedad definida en el archivo
     * de configuracion. En este caso la variable es app.tasks-per-page
     */
    @Value("${app.max-tasks-per-page}")
    private int maxTasksPerPage;

    /**
     * Retorna un map con información de la aplicación
     * @return el map con información de la aplicación.
     */
    @GetMapping
    public Map<String, Object> getAppInfo() {
        Map<String, Object> map = new HashMap<>();
        map.put("appName", appName);
        map.put("appVersion", appVersion);
        map.put("maxTasksPerPage", maxTasksPerPage);
        return map;
    }
}
