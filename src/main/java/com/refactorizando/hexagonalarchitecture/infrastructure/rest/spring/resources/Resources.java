package com.refactorizando.hexagonalarchitecture.infrastructure.rest.spring.resources;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.refactorizando.hexagonalarchitecture.application.service.UserService;
import com.refactorizando.hexagonalarchitecture.infrastructure.rest.spring.dto.UserDto;
import com.refactorizando.hexagonalarchitecture.infrastructure.rest.spring.mapper.UserMapper;
import lombok.RequiredArgsConstructor;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Adaptador de Entrada - REST)</li>
 *   <li><b>Tipo de componente:</b> Adaptador de Entrada / Primario (Driving REST Adapter / Controller)</li>
 *   <li><b>Dirección / Rol:</b> Entrada (invoca al núcleo desde el exterior)</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Expone los casos de uso de la aplicación a través de endpoints HTTP/REST (Spring MVC).
 * Recibe peticiones externas, transforma {@link UserDto} a {@code User} usando
 * {@link UserMapper}, delega la ejecución a {@link UserService} y devuelve la respuesta HTTP.
 * En una evolución más estricta, inyectaría puertos de entrada (ej. {@code GetUserUseCase} y
 * {@code CreateUserUseCase}) en lugar de la implementación concreta {@link UserService}.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Depende de la capa de aplicación (puertos/servicios de entrada) y de sus propios DTOs y
 * mappers REST. No debe contener lógica de negocio ni acceder directamente a la base de datos.
 * </p>
 */
@RequiredArgsConstructor
@RestController
public class Resources {

  private final UserService userService;

  private final UserMapper userMapper;

  @GetMapping("users/user/{id}")
  public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {

    return new ResponseEntity<>(userMapper.toDto(userService.getUser(id)), HttpStatus.OK);

  }

  @PostMapping("users")
  public ResponseEntity<UserDto> saveUser(@RequestBody UserDto userDto) {

    return new ResponseEntity<>(userMapper.toDto(userService.saveUser(userMapper.toDomain(userDto))),
        HttpStatus.CREATED);

  }

}
