package com.refactorizando.hexagonalarchitecture.application.service;

import com.refactorizando.hexagonalarchitecture.application.repository.UserRepository;
import com.refactorizando.hexagonalarchitecture.domain.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Aplicación (Casos de Uso y Puertos)</li>
 *   <li><b>Tipo de componente:</b> Servicio de Aplicación / Implementación de Casos de Uso</li>
 *   <li><b>Dirección / Rol:</b> Orquestación del núcleo de aplicación</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Orquesta el flujo de los casos de uso del negocio relacionados con {@link User}
 * (consultar y guardar usuarios), coordinando el dominio con los puertos de salida
 * como {@link UserRepository}. En una versión más estricta, esta clase implementaría
 * interfaces explícitas de puertos de entrada (ej. {@code GetUserUseCase}, {@code CreateUserUseCase}).
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Depende únicamente del dominio y de los puertos de la capa de aplicación. No debe depender
 * de Spring ni de detalles de infraestructura; su instanciación como bean se delega a la capa
 * de configuración ({@code SpringBootServiceConfig}).
 * </p>
 */
@RequiredArgsConstructor
@Slf4j
public class UserService {

  private final UserRepository userRepository;

  public User getUser(Long id) {

    return userRepository.findById(id);
  }

  public User saveUser(User user) {

    return userRepository.save(user);

  }
}
