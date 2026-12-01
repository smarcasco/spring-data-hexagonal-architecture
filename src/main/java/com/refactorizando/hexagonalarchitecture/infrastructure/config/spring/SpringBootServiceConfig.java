package com.refactorizando.hexagonalarchitecture.infrastructure.config.spring;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.refactorizando.hexagonalarchitecture.application.repository.UserRepository;
import com.refactorizando.hexagonalarchitecture.application.service.UserService;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Configuración / Wiring)</li>
 *   <li><b>Tipo de componente:</b> Configuración de Inyección de Dependencias (Composition Root)</li>
 *   <li><b>Dirección / Rol:</b> Cableado entre puertos, servicios de aplicación y adaptadores</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Registra como beans de Spring los servicios de la capa de aplicación ({@link UserService})
 * inyectándoles las implementaciones concretas de los puertos de salida ({@link UserRepository}).
 * Gracias a esta clase, {@code UserService} no necesita anotaciones de Spring como {@code @Service},
 * manteniéndose agnóstico al framework.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Conecta la infraestructura con la capa de aplicación actuando como punto de composición.
 * </p>
 */
@Configuration
public class SpringBootServiceConfig {


  @Bean
  public UserService userService(UserRepository userRepository) {
    return new UserService(userRepository);
  }
}