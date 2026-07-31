package com.miguel.spring_gestor_tareas.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import javax.sql.DataSource;

/**
 * Clase de configuración de Spring que define los beans de {@link javax.sql.DataSource}
 * según el perfil activo de la aplicación.
 *
 * <p>La anotación {@code @Configuration} indica que esta clase contiene definiciones
 * de beans que serán gestionados por el contenedor de Spring.</p>
 *
 * <p>Dependiendo del perfil activo (por ejemplo, "dev" o "prod"), se instanciará
 * un {@link com.zaxxer.hikari.HikariDataSource} diferente.</p>
 *
 * <p>Uso típico: activar el perfil deseado en application.yml con:
 * <pre>
 * spring:
 *   profiles:
 *     active: dev
 * </pre>
 * </p>
 */
@Configuration
public class DataSourceConfig {

    /**
     * Define un bean de tipo {@link javax.sql.DataSource} para el perfil "dev".
     *
     * <p>La anotación {@code @Bean} indica que el método devuelve un objeto que
     * será registrado en el contexto de Spring como un bean.</p>
     *
     * <p>La anotación {@code @Profile("dev")} asegura que este bean solo se
     * cargará cuando el perfil activo sea "dev".</p>
     *
     * @return una instancia de {@link com.zaxxer.hikari.HikariDataSource} para desarrollo
     */
//    @Bean
//    @Profile("dev")
//    public DataSource devDataSource() {
//        return new HikariDataSource();
//    }

    /**
     * Define un bean de tipo {@link javax.sql.DataSource} para el perfil "prod".
     *
     * <p>La anotación {@code @Bean} indica que el método devuelve un objeto que
     * será registrado en el contexto de Spring como un bean.</p>
     *
     * <p>La anotación {@code @Profile("prod")} asegura que este bean solo se
     * cargará cuando el perfil activo sea "prod".</p>
     *
     * @return una instancia de {@link com.zaxxer.hikari.HikariDataSource} para producción
     */
//    @Bean
//    @Profile("prod")
//    public DataSource prodDataSource() {
//        return new HikariDataSource();
//    }
}
