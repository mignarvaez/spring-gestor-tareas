package com.miguel.spring_gestor_tareas.config;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Clase de configuración que mapea todas las propiedades definidas en el archivo
 * application.yml bajo el prefijo "app". Util cuando se definen muchas propiedades.
 *
 * <p>Ejemplo en application.yml:</p>
 * <pre>
 * app:
 *   name: Gestor de tareas
 *   version: 1.0.0
 *   max-tasks-per-page: 10
 * </pre>
 *
 * <p>Las propiedades anteriores se inyectan automáticamente en los campos
 * de esta clase gracias a la anotación {@code @ConfigurationProperties}.</p>
 *
 * <ul>
 *   <li>{@code name} → Nombre de la aplicación.</li>
 *   <li>{@code version} → Versión actual de la aplicación.</li>
 *   <li>{@code maxTasksPerPage} → Número máximo de tareas por página.</li>
 * </ul>
 *
 * <p>La anotación {@code @Configuration} indica que esta clase forma parte
 * del contexto de configuración de Spring, es decir en esta clase se puede
 * declarar y gestionar beans que serán parte del ApplicationContext.
 * {@code @Data} (de Lombok) genera automáticamente getters, setters, equals, hashCode
 * y toString.</p>
 */
@Configuration
@ConfigurationProperties(prefix = "app")
@Data
public class AppProperties {

    // Se agregan validaciones en la configuración. Si no se cumplen con las restricciones
    // especificadas la aplicación no iniciará..
    /**
     * El nombre de la aplicación que no puede ser nulo ni vacio
     */
    @NotBlank
    private String name;

    /**
     * La versión de la aplicación que no puede ser nula ni vacia
     */
    @NotBlank
    private String version;

    /**
     * El numero minimo de tareas es 1, el máximo es 20.
     */
    @Min(1)
    @Max(20)
    private int maxTasksPerPage;
}
