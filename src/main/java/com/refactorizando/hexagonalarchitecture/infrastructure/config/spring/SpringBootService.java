package com.refactorizando.hexagonalarchitecture.infrastructure.config.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Configuración / Bootstrap)</li>
 *   <li><b>Tipo de componente:</b> Punto de Entrada / Arranque de la Aplicación (Bootstrap)</li>
 *   <li><b>Dirección / Rol:</b> Ensamblaje y ejecución del framework</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Inicializa el contenedor de Spring Boot y escanea los componentes de la capa de
 * infraestructura. Al residir en {@code infrastructure}, mantiene el núcleo de negocio
 * ({@code domain} y {@code application}) desacoplado del mecanismo de arranque.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Pertenece a la capa externa de infraestructura y conoce el framework Spring Boot para
 * levantar y cablear toda la aplicación.
 * </p>
 */
@SpringBootApplication(scanBasePackages = "com.refactorizando.hexagonalarchitecture.infrastructure")
@EntityScan(basePackages = "com.refactorizando.hexagonalarchitecture.domain")
public class SpringBootService {

  public static void main(String[] args) {
    SpringApplication.run(SpringBootService.class, args);
  }

}