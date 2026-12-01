package com.refactorizando.hexagonalarchitecture.infrastructure.rest.spring.mapper;

import org.mapstruct.Mapper;

import com.refactorizando.hexagonalarchitecture.domain.User;
import com.refactorizando.hexagonalarchitecture.infrastructure.rest.spring.dto.UserDto;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Adaptador de Entrada - REST)</li>
 *   <li><b>Tipo de componente:</b> Mapper de Entrada/Salida REST (DTO ↔ Dominio)</li>
 *   <li><b>Dirección / Rol:</b> Primario / Entrada (Driving)</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Traduce los objetos {@link UserDto} recibidos o devueltos por los endpoints HTTP hacia y
 * desde la entidad de dominio {@link User}, protegiendo al núcleo de los detalles del
 * formato de transporte HTTP/JSON.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Conoce tanto el DTO de infraestructura como el modelo de dominio. Solo debe ser utilizado
 * por el adaptador de entrada REST ({@code Resources}).
 * </p>
 */
@Mapper(componentModel = "spring")
public interface UserMapper {

  UserDto toDto (User user);

  User toDomain(UserDto userDto);
}
