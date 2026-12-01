package com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.mapper;

import org.mapstruct.Mapper;

import com.refactorizando.hexagonalarchitecture.domain.User;
import com.refactorizando.hexagonalarchitecture.infrastructure.db.springdata.dbo.UserEntity;

/**
 * <h2>Arquitectura Hexagonal</h2>
 * <ul>
 *   <li><b>Capa:</b> Infraestructura (Adaptador de Salida - Persistencia)</li>
 *   <li><b>Tipo de componente:</b> Mapper de Persistencia (DBO ↔ Dominio)</li>
 *   <li><b>Dirección / Rol:</b> Secundario / Salida (Driven)</li>
 * </ul>
 *
 * <p><b>Función dentro de la arquitectura:</b><br>
 * Actúa como traductor (capa anticorrupción) entre la entidad de base de datos
 * {@link UserEntity} y la entidad de dominio {@link User}, permitiendo que ambos modelos
 * evolucionen de forma independiente.
 * </p>
 *
 * <p><b>Reglas de dependencia:</b><br>
 * Conoce tanto el modelo de dominio como el DBO de persistencia. Solo debe ser invocado
 * por el adaptador de persistencia ({@code UserDboRepository}).
 * </p>
 */
@Mapper(componentModel = "spring")
public interface UserEntityMapper {

  User toDomain(UserEntity userEntity);

  UserEntity toDbo(User user);


}
