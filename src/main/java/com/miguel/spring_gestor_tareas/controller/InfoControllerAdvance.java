package com.miguel.spring_gestor_tareas.controller;

import com.miguel.spring_gestor_tareas.config.AppProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * Controlador que leera las propiedades de la aplicación usando la clase de configuracion
 * AppProperties.java
 */
@RestController
@RequestMapping("/api/v1/info/advanced")
public class InfoControllerAdvance {

    /**
     * El objeto apProperties
     */
    private final AppProperties appProperties;

    /**
     * Constructor que inyecta el objeto de configuracion appProperties
     * @param appProperties el objeto de configuración
     */
    public InfoControllerAdvance(AppProperties appProperties) {
        this.appProperties = appProperties;
    }

    /**
     * Retorna las propiedades personalizadas desde el objeto appProperties
     * @return las propiedades personalizadas de la aplicación
     */
    @GetMapping
    public Map<String, Object> getAppInfo()
    {
        Map<String, Object> map = new HashMap<>();
        map.put("appName", appProperties.getName());
        map.put("appVersion", appProperties.getVersion());
        map.put("maxTasksPerPage", appProperties.getMaxTasksPerPage());
        return map;
    }
}
